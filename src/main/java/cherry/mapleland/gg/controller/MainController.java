package cherry.mapleland.gg.controller;

import cherry.mapleland.gg.dto.ItemRegisterDTO;
import cherry.mapleland.gg.dto.ItemTradeOptionDTO;
import cherry.mapleland.gg.dto.SearchRequestDTO;
import cherry.mapleland.gg.entity.MapleEquipment;
import cherry.mapleland.gg.entity.MapleSubBaseCode;
import cherry.mapleland.gg.service.EquipService;
import cherry.mapleland.gg.service.InputSelectService;
import cherry.mapleland.gg.service.MultiSelectService;
import cherry.mapleland.gg.service.SubBaseCdService;
import cherry.mapleland.gg.util.Pair;
import cherry.mapleland.gg.util.Triple;
import cherry.mapleland.gg.vo.CommentSelectVo;
import cherry.mapleland.gg.vo.ItemStatVo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("main")
public class MainController {

    private final SubBaseCdService subBaseCdService;
    private final EquipService equipService;
    private final MultiSelectService multiSelectService;
    private final InputSelectService inputSelectService;

    @GetMapping("/equipType")
    public List<MapleSubBaseCode> getEquipType() {
        return subBaseCdService.equipTypeSubBaseCd();
    }

    @GetMapping("/attackSpeedType")
    public List<MapleSubBaseCode> getAttackSpeedType() { return subBaseCdService.attackSpeedSubBaseCd(); }

    @GetMapping("/mainItems")
    public List<MapleEquipment> mainItems() { return equipService.MainItems(); }

    // 아이템 검색 컨트롤러
    @GetMapping("/selectItem")
    public List<MapleEquipment> multiSelect(@RequestParam(value="select", defaultValue="") String value) {

        List<String> values;
        if(value.isEmpty()) {
            values = null;
        } else {
            values = Arrays.asList(value.split(", "));
        }

        return multiSelectService.multiSelectEquips(values);
    }

    @PostMapping("/itemContent")
    public Pair<Integer, List<MapleEquipment>> itemContextSearch(@RequestBody SearchRequestDTO requestDto) {

        String equipType = requestDto.getEquipType();
        String context = requestDto.getContext();
        int page = requestDto.getPage();

        return inputSelectService.inputSearch(equipType, context, page);
    }

    @PostMapping("/itemTrade")
    public Triple<List<MapleEquipment>, List<ItemStatVo>, List<ItemStatVo>> tradeItemList(@RequestParam(value="equipNumbers") String equipNumbers, @RequestParam(value="orderBy") String orderBy) {
        String[] splitEquipNo = equipNumbers.split(", ");
        long[] parseEquipNo = new long[splitEquipNo.length];

        for(int i = 0; i < splitEquipNo.length; i++) {
            parseEquipNo[i] = Long.parseLong(splitEquipNo[i]);
        }

        List<MapleEquipment> equips = equipService.findEquips(parseEquipNo);
        List<ItemStatVo> sellItems = equipService.tradeItems(parseEquipNo, orderBy, "01");
        List<ItemStatVo> buyItems = equipService.tradeItems(parseEquipNo, orderBy, "02");

        return new Triple<>(equips, sellItems, buyItems);
    }

    @PostMapping("/itemTypeTrade")
    public Pair<List<ItemStatVo>, List<ItemStatVo>> equipTypeTradeItem(@RequestParam(value="equipTypeCd") String equipTypeCd, @RequestParam(value="orderBy") String orderBy) {

        return equipService.tradeEquipTypeItems(equipTypeCd, orderBy);
    }


    @PostMapping("/itemTradeOrder")
    public ResponseEntity<Pair<List<ItemStatVo>, List<ItemStatVo>>> tradeItemOrderList(@RequestBody ItemTradeOptionDTO requestDto) {

        List<ItemStatVo> sellItems = equipService.tradeItemsOrder(requestDto, "01");
        List<ItemStatVo> buyItems = equipService.tradeItemsOrder(requestDto, "02");

        // 처리 후 응답
        Pair<List<ItemStatVo>, List<ItemStatVo>> result = new Pair<>(sellItems, buyItems);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/itemRegisterSearch")
    public List<MapleEquipment> itemRegisterSearch(@RequestParam(value="equipTypeCd") String equipTypeCd, @RequestParam(value="searchWord") String searchWord) {

        return inputSelectService.tradeAddItemSearch(equipTypeCd, searchWord);
    }

    @PostMapping("/itemRegister")
    public ResponseEntity<?> registerItem(@RequestBody ItemRegisterDTO requestItem) {
        try {

            Pair<Long, Long> sellAndBuyCnt = equipService.findSellBuyCnt(requestItem.getUserId());

            if(sellAndBuyCnt.getFirst() == 0 && requestItem.getTradeCd().equals("01")) {
                return ResponseEntity.ok("더 이상 아이템 판매글을 올릴 수 없습니다.");
            }

            if(sellAndBuyCnt.getSecond() == 0 && requestItem.getTradeCd().equals("02")) {
                return ResponseEntity.ok("더 이상 아이템 구매글을 올릴 수 없습니다.");
            }

            equipService.registerItem(requestItem);
            return ResponseEntity.ok("아이템이 등록되었습니다.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("아이템 등록 실패: " + e.getMessage());
        }
    }

    @PostMapping("/itemComment")
    public List<CommentSelectVo> itemComments(@RequestParam(value="itemNumber") String itemNumber) {

        return equipService.selectedComment(itemNumber);
    }

    @PostMapping("/CommentCR")
    public List<CommentSelectVo> CRComments(@RequestParam(value="tradeNo") String tradeNo, @RequestParam(value="id") String id, @RequestParam(value="text") String text) {

        equipService.registerComment(tradeNo, id, text);
        return equipService.selectedComment(tradeNo);
    }

    @PostMapping("/CommentDR")
    public List<CommentSelectVo> DRComments(@RequestParam(value="tradeNo") String tradeNo, @RequestParam(value="commentNo") long commentNo) {

        equipService.deleteComment(commentNo);
        return equipService.selectedComment(tradeNo);
    }

    @PostMapping("/CommentUR")
    public List<CommentSelectVo> URComments(@RequestParam(value="tradeNo") String tradeNo, @RequestParam(value="commentNo") long commentNo, @RequestParam(value="text") String text) {

        equipService.updateComment(commentNo, text);
        return equipService.selectedComment(tradeNo);
    }

    @PostMapping("/tradeComplete")
    public void tradeComplete(@RequestParam(value="tradeNo") long tradeNo) {
        equipService.itemTradeComplete(tradeNo);
    }

    @PostMapping("/tradeItemDelete")
    public void tradeItemDelete(@RequestParam(value="tradeNo") long tradeNo) {
        equipService.itemDelete(tradeNo);
    }
}
