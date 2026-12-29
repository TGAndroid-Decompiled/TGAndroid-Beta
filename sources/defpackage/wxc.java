package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_chatlists;
public final class wxc implements Vector.TLDeserializer {
    public final byte a;

    public wxc(byte b) {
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
        TLObject tLObject8 = null;
        TLObject tLObject9 = null;
        TLObject tLObject10 = null;
        TLObject tLObject11 = null;
        TLObject tLObject12 = null;
        TLObject tLObject13 = null;
        TLObject tLObject14 = null;
        switch (this.a) {
            case 0:
                if (-373643672 != i) {
                    int i2 = h3c.a;
                } else {
                    tLObject = new TLObject();
                }
                return (h3c) TLObject.TLdeserialize("folderPeer", tLObject, inputSerializedData, i, z);
            case 1:
                return u3c.a(inputSerializedData, i, z);
            case 2:
                int i3 = wkc.a;
                if (i != -901375139) {
                    if (i == -118740917) {
                        tLObject14 = new TLObject();
                    }
                } else {
                    tLObject14 = new TLObject();
                }
                return (wkc) TLObject.TLdeserialize("PeerLocated", tLObject14, inputSerializedData, i, z);
            case 3:
                return m0c.a(inputSerializedData, i, z);
            case 4:
                return tnc.a(inputSerializedData, i, z);
            case 5:
                return rvc.a(inputSerializedData, i, z);
            case 6:
                if (-1083010565 != i) {
                    int i4 = e4d.a;
                } else {
                    tLObject13 = new TLObject();
                }
                return (e4d) TLObject.TLdeserialize("videoMessageTrackEvent", tLObject13, inputSerializedData, i, z);
            case 7:
                return TLRPC.WebPageAttribute.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return xpc.a(inputSerializedData, i, z);
            case 9:
                int i5 = ypc.a;
                switch (i) {
                    case -2037765467:
                        tLObject12 = new TLObject();
                        break;
                    case -2036501105:
                        tLObject12 = new TLObject();
                        break;
                    case -1592506512:
                        tLObject12 = new TLObject();
                        break;
                    case -449327402:
                        tLObject12 = new TLObject();
                        break;
                    case -391902247:
                        tLObject12 = new TLObject();
                        break;
                    case 12467706:
                        tLObject12 = new TLObject();
                        break;
                    case 878931416:
                        ?? tLObject15 = new TLObject();
                        tLObject15.file_hash = new ArrayList<>();
                        tLObject12 = tLObject15;
                        break;
                    case 1717706985:
                        ?? tLObject16 = new TLObject();
                        tLObject16.file_hash = new ArrayList<>();
                        tLObject12 = tLObject16;
                        break;
                    case 2054162547:
                        tLObject12 = new TLObject();
                        break;
                }
                return (ypc) TLObject.TLdeserialize("SecureValueError", tLObject12, inputSerializedData, i, z);
            case 10:
                if (-1392388579 != i) {
                    int i6 = isb.a;
                } else {
                    tLObject11 = new TLObject();
                }
                return (isb) TLObject.TLdeserialize("authorization", tLObject11, inputSerializedData, i, z);
            case 11:
                return eub.a(inputSerializedData, i, z);
            case 12:
                return czb.a(inputSerializedData, i, z);
            case 13:
                if (54448129 != i) {
                    int i7 = xzb.a;
                } else {
                    tLObject10 = new TLObject();
                }
                return (xzb) TLObject.TLdeserialize("connectedBot", tLObject10, inputSerializedData, i, z);
            case 14:
                return TLRPC.EmojiStatus.TLdeserialize(inputSerializedData, i, z);
            case 15:
                if (-1738457409 != i) {
                    int i8 = mkc.a;
                } else {
                    tLObject9 = new TLObject();
                }
                return (mkc) TLObject.TLdeserialize("passkey", tLObject9, inputSerializedData, i, z);
            case 16:
                return TLRPC.Theme.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return m4d.TLdeserialize(inputSerializedData, i, z);
            case 18:
                if (-1493633966 != i) {
                    int i9 = y4d.a;
                } else {
                    tLObject8 = new TLObject();
                }
                return (y4d) TLObject.TLdeserialize("webAuthorization", tLObject8, inputSerializedData, i, z);
            case 19:
                return c5d.a(inputSerializedData, i, z);
            case 20:
                if (-707511254 != i) {
                    int i10 = r7d.a;
                } else {
                    tLObject7 = new TLObject();
                }
                return (r7d) TLObject.TLdeserialize("agentModel", tLObject7, inputSerializedData, i, z);
            case 21:
                if (1194491015 != i) {
                    int i11 = t7d.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (t7d) TLObject.TLdeserialize("agentProvider", tLObject6, inputSerializedData, i, z);
            case 22:
                if (2018344464 != i) {
                    int i12 = u7d.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (u7d) TLObject.TLdeserialize("agent.providerKey", tLObject5, inputSerializedData, i, z);
            case 23:
                return srb.a(inputSerializedData, i, z);
            case 24:
                return utb.a(inputSerializedData, i, z);
            case 25:
                if (531458253 != i) {
                    int i13 = lub.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (lub) TLObject.TLdeserialize("channelAdminLogEvent", tLObject4, inputSerializedData, i, z);
            case 26:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 27:
                if (-1206095820 != i) {
                    int i14 = kqc.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (kqc) TLObject.TLdeserialize("sendAsPeer", tLObject3, inputSerializedData, i, z);
            case 28:
                if (1124938064 != i) {
                    int i15 = urc.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (urc) TLObject.TLdeserialize("sponsoredMessageReportOption", tLObject2, inputSerializedData, i, z);
            default:
                return TL_chatlists.TL_exportedChatlistInvite.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
