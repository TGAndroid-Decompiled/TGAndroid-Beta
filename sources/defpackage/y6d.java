package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_chatlists;
public final class y6d implements Vector.TLDeserializer {
    public final byte a;

    public y6d(byte b) {
        this.a = b;
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        TLObject tLObject2 = null;
        azb azbVar = null;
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
        TLObject tLObject15 = null;
        TLObject tLObject16 = null;
        TLObject tLObject17 = null;
        TLObject tLObject18 = null;
        TLObject tLObject19 = null;
        TLObject tLObject20 = null;
        TLObject tLObject21 = null;
        switch (this.a) {
            case 0:
                return TL_chatlists.TL_exportedChatlistInvite.TLdeserialize(inputSerializedData, i, z);
            case 1:
                if (2078997125 != i) {
                    int i2 = nxb.a;
                } else {
                    tLObject = new TLObject();
                }
                return (nxb) TLObject.TLdeserialize("communityPeerRequest", tLObject, inputSerializedData, i, z);
            case 2:
                if (-386039788 != i) {
                    int i3 = dic.a;
                } else {
                    tLObject21 = new TLObject();
                }
                return (dic) TLObject.TLdeserialize("peerBlocked", tLObject21, inputSerializedData, i, z);
            case 3:
                if (496600883 != i) {
                    int i4 = sxb.a;
                } else {
                    tLObject20 = new TLObject();
                }
                return (sxb) TLObject.TLdeserialize("contactBirthday", tLObject20, inputSerializedData, i, z);
            case 4:
                if (341499403 != i) {
                    int i5 = rxb.a;
                } else {
                    tLObject19 = new TLObject();
                }
                return (rxb) TLObject.TLdeserialize("contact", tLObject19, inputSerializedData, i, z);
            case 5:
                if (-1052885936 != i) {
                    int i6 = m1c.a;
                } else {
                    tLObject18 = new TLObject();
                }
                return (m1c) TLObject.TLdeserialize("importedContact", tLObject18, inputSerializedData, i, z);
            case 6:
                if (1558266229 != i) {
                    int i7 = xjc.a;
                } else {
                    tLObject17 = new TLObject();
                }
                return (xjc) TLObject.TLdeserialize("popularContact", tLObject17, inputSerializedData, i, z);
            case 7:
                if (-963180333 != i) {
                    int i8 = dpc.a;
                } else {
                    tLObject16 = new TLObject();
                }
                return (dpc) TLObject.TLdeserialize("sponsoredPeer", tLObject16, inputSerializedData, i, z);
            case 8:
                if (-75283823 != i) {
                    int i9 = wsc.a;
                } else {
                    ?? tLObject22 = new TLObject();
                    tLObject22.peers = new ArrayList<>();
                    tLObject15 = tLObject22;
                }
                return (wsc) TLObject.TLdeserialize("topPeerCategoryPeers", tLObject15, inputSerializedData, i, z);
            case 9:
                int i10 = h0c.a;
                if (i != 1697598577) {
                    if (i != 1810307195) {
                        if (i == 2121511845) {
                            tLObject14 = new TLObject();
                        }
                    } else {
                        tLObject14 = new TLObject();
                    }
                } else {
                    ?? tLObject23 = new TLObject();
                    tLObject23.messages = new ArrayList<>();
                    tLObject14 = tLObject23;
                }
                return (h0c) TLObject.TLdeserialize("FeedItem", tLObject14, inputSerializedData, i, z);
            case 10:
                if (-1310347068 != i) {
                    int i11 = a8d.a;
                } else {
                    tLObject13 = new TLObject();
                }
                return (a8d) TLObject.TLdeserialize("feed.hiddenChannel", tLObject13, inputSerializedData, i, z);
            case 11:
                if (1816553187 != i) {
                    int i12 = f8d.a;
                } else {
                    tLObject12 = new TLObject();
                }
                return (f8d) TLObject.TLdeserialize("feed.interestCategory", tLObject12, inputSerializedData, i, z);
            case 12:
                if (-1014526429 != i) {
                    int i13 = t8d.a;
                } else {
                    ?? tLObject24 = new TLObject();
                    tLObject24.country_codes = new ArrayList<>();
                    tLObject11 = tLObject24;
                }
                return (t8d) TLObject.TLdeserialize("help.country", tLObject11, inputSerializedData, i, z);
            case 13:
                if (1107543535 != i) {
                    int i14 = u8d.a;
                } else {
                    ?? tLObject25 = new TLObject();
                    tLObject25.prefixes = new ArrayList<>();
                    tLObject25.patterns = new ArrayList<>();
                    tLObject10 = tLObject25;
                }
                return (u8d) TLObject.TLdeserialize("help.countryCode", tLObject10, inputSerializedData, i, z);
            case 14:
                if (-1377014082 != i) {
                    int i15 = c9d.a;
                } else {
                    tLObject9 = new TLObject();
                }
                return (c9d) TLObject.TLdeserialize("help.peerColorOption", tLObject9, inputSerializedData, i, z);
            case 15:
                int i16 = flc.a;
                switch (i) {
                    case -1294306862:
                        tLObject8 = new TLObject();
                        break;
                    case -1188296222:
                        tLObject8 = new TLObject();
                        break;
                    case -1140172836:
                        tLObject8 = new TLObject();
                        break;
                    case -347535331:
                        tLObject8 = new TLObject();
                        break;
                    case 1189204285:
                        tLObject8 = new TLObject();
                        break;
                }
                return (flc) TLObject.TLdeserialize("RecentMeUrl", tLObject8, inputSerializedData, i, z);
            case 16:
                if (-7173643 != i) {
                    int i17 = ksc.a;
                } else {
                    tLObject7 = new TLObject();
                }
                return (ksc) TLObject.TLdeserialize("timezone", tLObject7, inputSerializedData, i, z);
            case 17:
                return TLRPC.StickerSet.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return rrc.TLdeserialize(inputSerializedData, i, z);
            case 19:
                if (-1815879042 != i) {
                    int i18 = cqb.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (cqb) TLObject.TLdeserialize("availableEffect", tLObject6, inputSerializedData, i, z);
            case 20:
                if (-1065882623 != i) {
                    int i19 = dqb.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (dqb) TLObject.TLdeserialize("availableReaction", tLObject5, inputSerializedData, i, z);
            case 21:
                if (-219353309 != i) {
                    int i20 = uub.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (uub) TLObject.TLdeserialize("chatAdminWithInvites", tLObject4, inputSerializedData, i, z);
            case 22:
                if (-1940201511 != i) {
                    int i21 = ewb.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (ewb) TLObject.TLdeserialize("chatInviteImporter", tLObject3, inputSerializedData, i, z);
            case 23:
                return zxb.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.ForumTopic.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return yxb.TLdeserialize(inputSerializedData, i, z);
            case 26:
                int i22 = azb.a;
                if (i != -2133693241) {
                    if (i != 154914612) {
                        if (i == 2056961449) {
                            azbVar = new azb();
                        }
                    } else {
                        azbVar = new azb();
                    }
                } else {
                    azbVar = new azb();
                }
                return (azb) TLObject.TLdeserialize("EmojiGroup", azbVar, inputSerializedData, i, z);
            case 27:
                return xzb.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_forumTopic.TLdeserialize(inputSerializedData, i, z);
            default:
                if (1653379620 != i) {
                    int i23 = mgc.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (mgc) TLObject.TLdeserialize("missingInvitee", tLObject2, inputSerializedData, i, z);
        }
    }
}
