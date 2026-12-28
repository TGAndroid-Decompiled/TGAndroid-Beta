package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;
public final class wbe implements Vector.TLDeserializer {
    public final byte a;

    public wbe(byte b) {
        this.a = b;
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        TLObject tLObject2 = null;
        TLObject tLObject3 = null;
        TLObject tLObject4 = null;
        ypb ypbVar = null;
        switch (this.a) {
            case 0:
                if (-103410961 != i) {
                    int i2 = cjd.a;
                } else {
                    tLObject = new TLObject();
                }
                return (cjd) TLObject.TLdeserialize("wallet.holderDc", tLObject, inputSerializedData, i, z);
            case 1:
                switch (i) {
                    case -1020528102:
                        ypbVar = ypb.attachMenuPeerTypeBotPM;
                        break;
                    case -247016673:
                        ypbVar = ypb.attachMenuPeerTypePM;
                        break;
                    case 84480319:
                        ypbVar = ypb.attachMenuPeerTypeChat;
                        break;
                    case 2080104188:
                        ypbVar = ypb.attachMenuPeerTypeBroadcast;
                        break;
                    case 2104224014:
                        ypbVar = ypb.attachMenuPeerTypeSameBotPM;
                        break;
                }
                if (ypbVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "AttachMenuPeerType", i, z);
                }
                return ypbVar;
            case 2:
                return qpb.a(inputSerializedData, i, z);
            case 3:
                return oqb.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return wlc.a(inputSerializedData, i, z);
            case 5:
                return g1d.a(inputSerializedData, i, z);
            case 6:
                return qzc.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TLRPC.ChatParticipant.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TLRPC.DocumentAttribute.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return p5c.a(inputSerializedData, i, z);
            case 10:
                return TLRPC.PhotoSize.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TLRPC.Document.TLdeserialize(inputSerializedData, i, z);
            case 12:
                int i3 = dkc.a;
                if (i != -1225711938) {
                    if (i == 1596792306) {
                        tLObject4 = new TLObject();
                    }
                } else {
                    tLObject4 = new TLObject();
                }
                return (dkc) TLObject.TLdeserialize("PremiumSubscriptionOption", tLObject4, inputSerializedData, i, z);
            case 13:
                return tub.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TLRPC.InputMedia.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return h3c.a(inputSerializedData, i, z);
            case 16:
                return mac.a(inputSerializedData, i, z);
            case 17:
                return ysc.a(inputSerializedData, i, z);
            case 18:
                return efc.a(inputSerializedData, i, z);
            case 19:
                return lsc.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TLRPC.ReactionCount.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return kfc.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return frb.a(inputSerializedData, i, z);
            case 23:
                return TLRPC.Message.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return qrc.a(inputSerializedData, i, z);
            case 25:
                if (-50416996 != i) {
                    int i4 = prc.a;
                } else {
                    ?? tLObject5 = new TLObject();
                    tLObject5.keyword = new ArrayList<>();
                    tLObject3 = tLObject5;
                }
                return (prc) TLObject.TLdeserialize("stickerKeyword", tLObject3, inputSerializedData, i, z);
            case 26:
                return pjc.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_keyboard.KeyboardInlineButtonRow.TLdeserialize(inputSerializedData, i, z);
            case 28:
                if (2002815875 != i) {
                    int i5 = kac.a;
                } else {
                    ?? tLObject6 = new TLObject();
                    tLObject6.buttons = new ArrayList<>();
                    tLObject2 = tLObject6;
                }
                return (kac) TLObject.TLdeserialize("keyboardButtonRow", tLObject2, inputSerializedData, i, z);
            default:
                return hsc.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
