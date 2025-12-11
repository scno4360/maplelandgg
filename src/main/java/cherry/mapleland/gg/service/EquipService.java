package cherry.mapleland.gg.service;

import cherry.mapleland.gg.dto.ItemRegisterDTO;
import cherry.mapleland.gg.dto.ItemTradeOptionDTO;
import cherry.mapleland.gg.entity.MapleComment;
import cherry.mapleland.gg.entity.MapleEquipment;
import cherry.mapleland.gg.entity.MapleTrade;
import cherry.mapleland.gg.entity.MapleUserInfo;
import cherry.mapleland.gg.mapper.ItemCommentMapper;
import cherry.mapleland.gg.mapper.ItemTradeMapper;
import cherry.mapleland.gg.repository.MapleCommentRep;
import cherry.mapleland.gg.repository.MapleEquipmentRep;
import cherry.mapleland.gg.repository.MapleTradeRep;
import cherry.mapleland.gg.repository.MapleUserInfoRep;
import cherry.mapleland.gg.util.Pair;
import cherry.mapleland.gg.vo.CommentSelectVo;
import cherry.mapleland.gg.vo.ItemStatVo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EquipService {

    private final ItemTradeMapper itemTradeMapper;
    private final ItemCommentMapper itemCommentMapper;

    private final MapleEquipmentRep mapleEquipmentRep;
    private final MapleTradeRep mapleTradeRep;
    private final MapleUserInfoRep mapleUserInfoRep;
    private final MapleCommentRep mapleCommentRep;

    public List<MapleEquipment> MainItems() {
        List<MapleEquipment> items = new ArrayList<>();

        long[] itemNumbers = {505L, 975L, 981L, 195L, 194L, 113L, 112L, 149L, 164L, 163L,
                            148L, 161L, 247L, 700L, 698L, 699L, 697L, 1440L, 1443L, 1444L};

        for (long itemNumber : itemNumbers) {

            MapleEquipment item = mapleEquipmentRep.findById(itemNumber).orElseThrow(() -> new RuntimeException("EquipNo not found"));
            items.add(item);
        }

        return items;
    }

    public List<MapleEquipment> findEquips(long[] numbers) {
        List<MapleEquipment> equips = new ArrayList<>();

        for(long number: numbers) {

            MapleEquipment equip = mapleEquipmentRep.findById(number).orElseThrow(() -> new RuntimeException("EquipNo not found"));
            equips.add(equip);
        }

        return equips;
    }

    public List<ItemStatVo> tradeItems(long[] numbers, String orderBy, String sellBuyType) {
        int[] rangeNotNull = {-1, -1};
        long[] priceOriginRange = {0L, 999999999999L};
        int[] upgradeOriginRange = {0, 10};

        return itemTradeMapper.tradeItemList(sellBuyType, numbers, priceOriginRange, rangeNotNull,
                                                                    rangeNotNull, rangeNotNull, rangeNotNull, rangeNotNull,
                                                                    rangeNotNull, rangeNotNull, rangeNotNull, rangeNotNull,
                                                                    rangeNotNull, rangeNotNull, rangeNotNull, upgradeOriginRange,
                                                                    upgradeOriginRange, 0, orderBy, null);
    }

    public Pair<List<ItemStatVo>, List<ItemStatVo>> tradeEquipTypeItems(String equipTypeCd, String orderBy) {
        int[] rangeNotNull = {-1, -1};
        long[] priceOriginRange = {0L, 999999999999L};
        int[] upgradeOriginRange = {0, 10};

        List<ItemStatVo> tradeSellList = itemTradeMapper.tradeItemList("01", null, priceOriginRange, rangeNotNull,
                rangeNotNull, rangeNotNull, rangeNotNull, rangeNotNull,
                rangeNotNull, rangeNotNull, rangeNotNull, rangeNotNull,
                rangeNotNull, rangeNotNull, rangeNotNull, upgradeOriginRange,
                upgradeOriginRange, 0, orderBy, equipTypeCd);

        List<ItemStatVo> tradeBuyList = itemTradeMapper.tradeItemList("02", null, priceOriginRange, rangeNotNull,
                rangeNotNull, rangeNotNull, rangeNotNull, rangeNotNull,
                rangeNotNull, rangeNotNull, rangeNotNull, rangeNotNull,
                rangeNotNull, rangeNotNull, rangeNotNull, upgradeOriginRange,
                upgradeOriginRange, 0, orderBy, equipTypeCd);

        return new Pair<>(tradeSellList, tradeBuyList);
    }

    public List<ItemStatVo> tradeItemsOrder(ItemTradeOptionDTO parameterDTO, String sellBuyType) {

        String[] splitEquipsNo;
        if(parameterDTO.getEquipsNo().isEmpty()) splitEquipsNo = null;
        else splitEquipsNo = parameterDTO.getEquipsNo().split(", ");

        long[] parseEquipsNo;
        if(splitEquipsNo == null) parseEquipsNo = null;
        else parseEquipsNo = new long[splitEquipsNo.length];

        if(parseEquipsNo != null) {
            for (int i = 0; i < parseEquipsNo.length; i++) {
                parseEquipsNo[i] = Long.parseLong(splitEquipsNo[i]);
            }
        }

        long parsePriceMin = parsingLong(parameterDTO.getPriceMin());
        long parsePriceMax = parsingLong(parameterDTO.getPriceMax());
        long[] priceRange = {parsePriceMin, parsePriceMax};

        int parseUpgradeSuccessCntMin = parsingInt(parameterDTO.getUpgradeSuccessCntMin());
        int parseUpgradeSuccessCntMax = parsingInt(parameterDTO.getUpgradeSuccessCntMax());
        int[] upgradeSuccessRange = {parseUpgradeSuccessCntMin, parseUpgradeSuccessCntMax};

        int atkMin = parsingInt(parameterDTO.getAtkMin());
        int atkMax = parsingInt(parameterDTO.getAtkMax());
        int[] atkRange = {atkMin, atkMax};

        int spellMin = parsingInt(parameterDTO.getSpellMin());
        int spellMax = parsingInt(parameterDTO.getSpellMax());
        int[] spellRange = {spellMin, spellMax};

        int strMin = parsingInt(parameterDTO.getStrMin());
        int strMax = parsingInt(parameterDTO.getStrMax());
        int[] strRange = {strMin, strMax};

        int dexMin = parsingInt(parameterDTO.getDexMin());
        int dexMax = parsingInt(parameterDTO.getDexMax());
        int[] dexRange = {dexMin, dexMax};

        int intMin = parsingInt(parameterDTO.getIntMin());
        int intMax = parsingInt(parameterDTO.getIntMax());
        int[] intRange = {intMin, intMax};

        int lukMin = parsingInt(parameterDTO.getLukMin());
        int lukMax = parsingInt(parameterDTO.getLukMax());
        int[] lukRange = {lukMin, lukMax};

        int physicalDefMin = parsingInt(parameterDTO.getPhysicalDefMin());
        int physicalDefMax = parsingInt(parameterDTO.getPhysicalDefMax());
        int[] physicalDefRange = {physicalDefMin, physicalDefMax};

        int magicalDefMin = parsingInt(parameterDTO.getMagicalDefMin());
        int magicalDefMax = parsingInt(parameterDTO.getMagicalDefMax());
        int[] magicalDefRange = {magicalDefMin, magicalDefMax};

        int accuracyMin = parsingInt(parameterDTO.getAccuracyMin());
        int accuracyMax = parsingInt(parameterDTO.getAccuracyMax());
        int[] accuracyRange = {accuracyMin, accuracyMax};

        int evasionRateMin = parsingInt(parameterDTO.getEvasionRateMin());
        int evasionRateMax = parsingInt(parameterDTO.getEvasionRateMax());
        int[] evasionRateRange = {evasionRateMin, evasionRateMax};

        int movementSpeedMin = parsingInt(parameterDTO.getMovementSpeedMin());
        int movementSpeedMax = parsingInt(parameterDTO.getMovementSpeedMax());
        int[] movementSpeedRange = {movementSpeedMin, movementSpeedMax};

        int jumpMin = parsingInt(parameterDTO.getJumpMin());
        int jumpMax = parsingInt(parameterDTO.getJumpMax());
        int[] jumpRange = {jumpMin, jumpMax};

        int upgradeCntMin = parsingInt(parameterDTO.getUpgradeCntMin());
        int upgradeCntMax = parsingInt(parameterDTO.getUpgradeCntMax());
        int[] upgradeCntRange = {upgradeCntMin, upgradeCntMax};

        String equipTypeCode = parameterDTO.getEquipTypeIndex().isEmpty() ? null : parameterDTO.getEquipTypeIndex();

        return itemTradeMapper.tradeItemList(   sellBuyType, parseEquipsNo, priceRange, atkRange,
                                                spellRange, strRange, dexRange, intRange,
                                                lukRange, accuracyRange, evasionRateRange, movementSpeedRange,
                                                jumpRange, physicalDefRange, magicalDefRange, upgradeSuccessRange,
                                                upgradeCntRange, parameterDTO.getItemAllShowYn(), parameterDTO.getOrderBy(), equipTypeCode
                                            );
    }

    public long parsingLong(String str) {

        long parseStr;

        try {
            parseStr = Long.parseLong(str);
        } catch(Exception e)  {
            parseStr = -1;
        }

        return parseStr;
    }

    public int parsingInt(String str) {

        int parseStr;

        try {
            parseStr = Integer.parseInt(str);
        } catch(Exception e) {
            parseStr = -1;
        }

        return parseStr;
    }

    public Pair<Long, Long> findSellBuyCnt(String userId) {
        MapleUserInfo findUser = mapleUserInfoRep.findById(userId).orElseThrow(() -> new RuntimeException("userId not found"));
        return new Pair<>(findUser.getSellCnt(), findUser.getBuyCnt());
    }
    public void registerItem(ItemRegisterDTO registerDTO) {

        MapleUserInfo findUser = mapleUserInfoRep.findById(registerDTO.getUserId()).orElseThrow(() -> new RuntimeException("userId not found"));
        MapleEquipment findOriginalEquip = mapleEquipmentRep.findById(registerDTO.getEquipNo()).orElseThrow(() -> new RuntimeException("equipNo not found"));

        MapleTrade item = MapleTrade.builder()
                                    .userId(findUser)
                                    .equipNo(findOriginalEquip)
                                    .tradeCd(registerDTO.getTradeCd())
                                    .price(registerDTO.getPrice())
                                    .attackPow(registerDTO.getAttackPow())
                                    .spellPow(registerDTO.getSpellPow())
                                    .str(registerDTO.getStr())
                                    .dex(registerDTO.getDex())
                                    .intelligence(registerDTO.getIntelligence())
                                    .luk(registerDTO.getLuk())
                                    .accuracy(registerDTO.getAccuracy())
                                    .evasionRate(registerDTO.getEvasionRate())
                                    .hp(registerDTO.getHp())
                                    .mp(registerDTO.getMp())
                                    .movementSpeed(registerDTO.getMovementSpeed())
                                    .jump(registerDTO.getJump())
                                    .upgradeSuccess(registerDTO.getUpgradeSuccess())
                                    .upgradeCnt(registerDTO.getUpgradeCnt())
                                    .bargainYn(registerDTO.getBargainYn())
                                    .itemComment(registerDTO.getComment())
                                    .createDt(LocalDateTime.now())
                                    .modifyDt(LocalDateTime.now())
                                    .physicalDefense(registerDTO.getPhysicalDefense())
                                    .magicDefense(registerDTO.getMagicDefense())
                                    .tradeYn(1)
                                    .build();

        mapleTradeRep.save(item);

        if(registerDTO.getTradeCd().equals("01")) findUser.setSellCnt(findUser.getSellCnt() - 1);
        else findUser.setBuyCnt(findUser.getBuyCnt() - 1);
        findUser.setModifyDt(LocalDateTime.now());

        mapleUserInfoRep.save(findUser);
    }

    public List<CommentSelectVo> selectedComment(String itemNo) {

        return itemCommentMapper.ItemCommentList(itemNo);
    }

    public void registerComment(String tradeNo, String id, String text) {

        long parseTradeNo = Long.parseLong(tradeNo);
        MapleTrade findTradeList = mapleTradeRep.findById(parseTradeNo).orElseThrow(() -> new RuntimeException("tradeNo not found"));

        MapleComment addComment = MapleComment.builder()
                                              .tradeNo(findTradeList)
                                              .userId(id)
                                              .text(text)
                                              .createDt(LocalDateTime.now())
                                              .modifyDt(LocalDateTime.now())
                                              .build();

        mapleCommentRep.save(addComment);
    }

    public void deleteComment(long commentNo) {

        MapleComment deleteComment = mapleCommentRep.findById(commentNo).orElseThrow(() -> new RuntimeException("commentNo not found"));
        mapleCommentRep.delete(deleteComment);
    }

    public void updateComment(long commentNo, String comment) {
        MapleComment updateComment = mapleCommentRep.findById(commentNo).orElseThrow(() -> new RuntimeException("commentNo not found"));
        updateComment.setText(comment);
        updateComment.setModifyDt(LocalDateTime.now());

        mapleCommentRep.save(updateComment);
    }

    public void itemTradeComplete(long tradeNo) {
        MapleTrade tradeSuccessItem = mapleTradeRep.findById(tradeNo).orElseThrow(() -> new RuntimeException("tradeNo not found"));

        tradeSuccessItem.setTradeYn(0);
        tradeSuccessItem.setModifyDt(LocalDateTime.now());
        mapleTradeRep.save(tradeSuccessItem);

        MapleUserInfo findUser = mapleUserInfoRep.findById(tradeSuccessItem.getUserId().getUserId()).orElseThrow(() -> new RuntimeException("userId not found"));
        if(tradeSuccessItem.getTradeCd().equals("01")) findUser.setSellCnt(findUser.getSellCnt() + 1);
        else findUser.setBuyCnt(findUser.getBuyCnt() + 1);
        findUser.setModifyDt(LocalDateTime.now());

        mapleUserInfoRep.save(findUser);
    }

    public void itemDelete(long tradeNo) {

        MapleTrade tradeDeleteItem = mapleTradeRep.findById(tradeNo).orElseThrow(() -> new RuntimeException("tradeNo not found"));
        mapleTradeRep.delete(tradeDeleteItem);

        List<MapleComment> relateComments = mapleCommentRep.findComments(tradeDeleteItem);
        mapleCommentRep.deleteAll(relateComments);

        MapleUserInfo findUser = mapleUserInfoRep.findById(tradeDeleteItem.getUserId().getUserId()).orElseThrow(() -> new RuntimeException("userId not found"));
        if(tradeDeleteItem.getTradeCd().equals("01")) findUser.setSellCnt(findUser.getSellCnt() + 1);
        else findUser.setBuyCnt(findUser.getBuyCnt() + 1);
        findUser.setModifyDt(LocalDateTime.now());

        mapleUserInfoRep.save(findUser);
    }
}