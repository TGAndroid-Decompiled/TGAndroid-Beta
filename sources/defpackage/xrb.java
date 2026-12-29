package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;
public final class xrb implements Vector.TLDeserializer {
    public final byte a;

    public xrb(byte b) {
        this.a = b;
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        TLObject tLObject2 = null;
        TLObject tLObject3 = null;
        tsc tscVar = null;
        TLObject tLObject4 = null;
        TLObject tLObject5 = null;
        TLObject tLObject6 = null;
        TLObject tLObject7 = null;
        TLObject tLObject8 = null;
        TLObject tLObject9 = null;
        TLObject tLObject10 = null;
        TLObject tLObject11 = null;
        w3c w3cVar = null;
        TLObject tLObject12 = null;
        TLObject tLObject13 = null;
        TLObject tLObject14 = null;
        TLObject tLObject15 = null;
        switch (this.a) {
            case 0:
                if (1165423600 != i) {
                    int i2 = zrb.a;
                } else {
                    tLObject = new TLObject();
                }
                return (zrb) TLObject.TLdeserialize("attachMenuBotIconColor", tLObject, inputSerializedData, i, z);
            case 1:
                return wrb.TLdeserialize(inputSerializedData, i, z);
            case 2:
                if (302717625 != i) {
                    int i3 = jub.a;
                } else {
                    tLObject15 = new TLObject();
                }
                return (jub) TLObject.TLdeserialize("businessWeeklyOpen", tLObject15, inputSerializedData, i, z);
            case 3:
                if (1981030077 != i) {
                    int i4 = uzb.a;
                } else {
                    tLObject14 = new TLObject();
                }
                return (uzb) TLObject.TLdeserialize("communityPeer", tLObject14, inputSerializedData, i, z);
            case 4:
                return TLRPC.Reaction.TLdeserialize(inputSerializedData, i, z);
            case 5:
                if (414687501 != i) {
                    int i5 = e0c.a;
                } else {
                    tLObject13 = new TLObject();
                }
                return (e0c) TLObject.TLdeserialize("dcOption", tLObject13, inputSerializedData, i, z);
            case 6:
                int i6 = v1c.a;
                if (i != -709641735) {
                    if (i == 594408994) {
                        ?? tLObject16 = new TLObject();
                        tLObject16.emoticons = new ArrayList<>();
                        tLObject12 = tLObject16;
                    }
                } else {
                    ?? tLObject17 = new TLObject();
                    tLObject17.emoticons = new ArrayList<>();
                    tLObject12 = tLObject17;
                }
                return (v1c) TLObject.TLdeserialize("EmojiKeyword", tLObject12, inputSerializedData, i, z);
            case 7:
                if (-592373577 != i) {
                    int i7 = w3c.a;
                } else {
                    w3cVar = new w3c();
                }
                return (w3c) TLObject.TLdeserialize("groupCallParticipantVideoSourceGroup", w3cVar, inputSerializedData, i, z);
            case 8:
                return sbc.a(inputSerializedData, i, z);
            case 9:
                return v8c.a(inputSerializedData, i, z);
            case 10:
                return aac.a(inputSerializedData, i, z);
            case 11:
                if (619505180 != i) {
                    int i8 = fac.a;
                } else {
                    tLObject11 = new TLObject();
                }
                return (fac) TLObject.TLdeserialize("inputSimBindDiagnosticSubscription", tLObject11, inputSerializedData, i, z);
            case 12:
                if (2062611199 != i) {
                    int i9 = iac.a;
                } else {
                    tLObject10 = new TLObject();
                }
                return (iac) TLObject.TLdeserialize("inputSimSlot", tLObject10, inputSerializedData, i, z);
            case 13:
                return pcc.a(inputSerializedData, i, z);
            case 14:
                if (-1059185703 != i) {
                    int i10 = occ.a;
                } else {
                    tLObject9 = new TLObject();
                }
                return (occ) TLObject.TLdeserialize("jsonObjectValue", tLObject9, inputSerializedData, i, z);
            case 15:
                return TL_keyboard.KeyboardButton.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return gdc.a(inputSerializedData, i, z);
            case 17:
                return jqc.a(inputSerializedData, i, z);
            case 18:
                if (-878074577 != i) {
                    int i11 = gvc.a;
                } else {
                    tLObject8 = new TLObject();
                }
                return (gvc) TLObject.TLdeserialize("todoItem", tLObject8, inputSerializedData, i, z);
            case 19:
                return lic.TLdeserialize(inputSerializedData, i, z);
            case 20:
                if (878078826 != i) {
                    int i12 = ikc.a;
                } else {
                    tLObject7 = new TLObject();
                }
                return (ikc) TLObject.TLdeserialize("pageTableCell", tLObject7, inputSerializedData, i, z);
            case 21:
                return dmc.a(inputSerializedData, i, z);
            case 22:
                if (2030298073 != i) {
                    int i13 = qic.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (qic) TLObject.TLdeserialize("messageReportOption", tLObject6, inputSerializedData, i, z);
            case 23:
                return tpc.a(inputSerializedData, i, z);
            case 24:
                return ipc.a(inputSerializedData, i, z);
            case 25:
                if (1170331218 != i) {
                    int i14 = irc.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (irc) TLObject.TLdeserialize("shareThemeBackdropOption", tLObject5, inputSerializedData, i, z);
            case 26:
                if (822231244 != i) {
                    int i15 = hsb.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (hsb) TLObject.TLdeserialize("auctionBidLevel", tLObject4, inputSerializedData, i, z);
            case 27:
                int i16 = ssc.a;
                if (i != 178266597) {
                    if (i == 984483112) {
                        tscVar = new tsc((byte) 0);
                    }
                } else {
                    tscVar = new tsc((byte) 1);
                }
                return (ssc) TLObject.TLdeserialize("StarGiftAuctionRound", tscVar, inputSerializedData, i, z);
            case 28:
                if (1411605001 != i) {
                    int i17 = ftc.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (ftc) TLObject.TLdeserialize("starsGiveawayWinnersOption", tLObject3, inputSerializedData, i, z);
            default:
                if (-305282981 != i) {
                    int i18 = mvc.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (mvc) TLObject.TLdeserialize("topPeer", tLObject2, inputSerializedData, i, z);
        }
    }
}
