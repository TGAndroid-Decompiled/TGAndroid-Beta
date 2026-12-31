package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;
public final class zgc implements Vector.TLDeserializer {
    public final byte a;

    public zgc(byte b) {
        this.a = b;
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        TLObject tLObject2 = null;
        TLObject tLObject3 = null;
        TLObject tLObject4 = null;
        TLObject tLObject5 = null;
        TLObject tLObject6 = null;
        TLObject tLObject7 = null;
        dxc dxcVar = null;
        TLObject tLObject8 = null;
        TLObject tLObject9 = null;
        TLObject tLObject10 = null;
        TLObject tLObject11 = null;
        lmc lmcVar = null;
        TLObject tLObject12 = null;
        switch (this.a) {
            case 0:
                return dhc.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TL_keyboard.PageButton.TLdeserialize(inputSerializedData, i, z);
            case 2:
                int i2 = zlc.a;
                switch (i) {
                    case -1188055347:
                        tLObject = new TLObject();
                        break;
                    case 635466748:
                        tLObject = new amc();
                        break;
                    case 794323004:
                        tLObject = new TLObject();
                        break;
                    case 1674209194:
                        tLObject = new amc();
                        break;
                }
                return (zlc) TLObject.TLdeserialize("PageListItem", tLObject, inputSerializedData, i, z);
            case 3:
                return emc.a(inputSerializedData, i, z);
            case 4:
                if (-1282352120 != i) {
                    int i3 = jmc.a;
                } else {
                    tLObject12 = new TLObject();
                }
                return (jmc) TLObject.TLdeserialize("pageRelatedArticle", tLObject12, inputSerializedData, i, z);
            case 5:
                if (-524237339 != i) {
                    int i4 = lmc.a;
                } else {
                    lmcVar = new lmc();
                }
                return (lmc) TLObject.TLdeserialize("pageTableRow", lmcVar, inputSerializedData, i, z);
            case 6:
                if (878078826 != i) {
                    int i5 = kmc.a;
                } else {
                    tLObject11 = new TLObject();
                }
                return (kmc) TLObject.TLdeserialize("pageTableCell", tLObject11, inputSerializedData, i, z);
            case 7:
                return poc.a(inputSerializedData, i, z);
            case 8:
                return uoc.TLdeserialize(inputSerializedData, i, z);
            case 9:
                if (2030298073 != i) {
                    int i6 = rhc.a;
                } else {
                    tLObject10 = new TLObject();
                }
                return (rhc) TLObject.TLdeserialize("messageReportOption", tLObject10, inputSerializedData, i, z);
            case 10:
                return cuc.a(inputSerializedData, i, z);
            case 11:
                return rtc.a(inputSerializedData, i, z);
            case 12:
                if (1170331218 != i) {
                    int i7 = rvc.a;
                } else {
                    tLObject9 = new TLObject();
                }
                return (rvc) TLObject.TLdeserialize("shareThemeBackdropOption", tLObject9, inputSerializedData, i, z);
            case 13:
                if (822231244 != i) {
                    int i8 = xkb.a;
                } else {
                    tLObject8 = new TLObject();
                }
                return (xkb) TLObject.TLdeserialize("auctionBidLevel", tLObject8, inputSerializedData, i, z);
            case 14:
                int i9 = cxc.a;
                if (i != 178266597) {
                    if (i == 984483112) {
                        dxcVar = new dxc((byte) 0);
                    }
                } else {
                    dxcVar = new dxc((byte) 1);
                }
                return (cxc) TLObject.TLdeserialize("StarGiftAuctionRound", dxcVar, inputSerializedData, i, z);
            case 15:
                if (1411605001 != i) {
                    int i10 = cyc.a;
                } else {
                    tLObject7 = new TLObject();
                }
                return (cyc) TLObject.TLdeserialize("starsGiveawayWinnersOption", tLObject7, inputSerializedData, i, z);
            case 16:
                return qzc.a(inputSerializedData, i, z);
            case 17:
                if (-50416996 != i) {
                    int i11 = pzc.a;
                } else {
                    ?? tLObject13 = new TLObject();
                    tLObject13.keyword = new ArrayList<>();
                    tLObject6 = tLObject13;
                }
                return (pzc) TLObject.TLdeserialize("stickerKeyword", tLObject6, inputSerializedData, i, z);
            case 18:
                return r9c.a(inputSerializedData, i, z);
            case 19:
                return ypc.a(inputSerializedData, i, z);
            case 20:
                if (-305282981 != i) {
                    int i12 = v1d.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (v1d) TLObject.TLdeserialize("topPeer", tLObject5, inputSerializedData, i, z);
            case 21:
                if (-373643672 != i) {
                    int i13 = eyb.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (eyb) TLObject.TLdeserialize("folderPeer", tLObject4, inputSerializedData, i, z);
            case 22:
                return xyb.a(inputSerializedData, i, z);
            case 23:
                int i14 = hnc.a;
                if (i != -901375139) {
                    if (i == -118740917) {
                        tLObject3 = new TLObject();
                    }
                } else {
                    tLObject3 = new TLObject();
                }
                return (hnc) TLObject.TLdeserialize("PeerLocated", tLObject3, inputSerializedData, i, z);
            case 24:
                return avb.a(inputSerializedData, i, z);
            case 25:
                return pqc.a(inputSerializedData, i, z);
            case 26:
                return a2d.a(inputSerializedData, i, z);
            case 27:
                return iqb.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_premiumGiftOption.TLdeserialize(inputSerializedData, i, z);
            default:
                if (-1083010565 != i) {
                    int i15 = wad.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (wad) TLObject.TLdeserialize("videoMessageTrackEvent", tLObject2, inputSerializedData, i, z);
        }
    }
}
