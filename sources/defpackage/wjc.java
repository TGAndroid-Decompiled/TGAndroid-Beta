package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public abstract class wjc extends TLObject {
    public boolean bottom;
    public int cachedHeight;
    public int cachedWidth;
    public ylc caption;
    public boolean first;
    public int groupId;
    public int level;
    public int mid;
    public int quoteLevels;
    public urc text;
    public TLRPC.PhotoSize thumb;
    public TLObject thumbObject;

    public static wjc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        mkc mkcVar;
        switch (i) {
            case -2143067670:
                mkcVar = new TLObject();
                break;
            case -1879401953:
                mkcVar = new TLObject();
                break;
            case -1702174239:
                mkcVar = new glc();
                break;
            case -1538310410:
                mkcVar = new TLObject();
                break;
            case -1468953147:
                mkcVar = new TLObject();
                break;
            case -1254983893:
                mkcVar = new TLObject();
                break;
            case -1162877472:
                mkcVar = new TLObject();
                break;
            case -1157691601:
                mkcVar = new TLObject();
                break;
            case -1085412734:
                mkcVar = new slc();
                break;
            case -1076861716:
                mkcVar = new TLObject();
                break;
            case -1066346178:
                mkcVar = new llc();
                break;
            case -840826671:
                mkcVar = new skc((byte) 1);
                break;
            case -837994576:
                mkcVar = new TLObject();
                break;
            case -650782469:
                mkcVar = new skc((byte) 0);
                break;
            case -640214938:
                mkcVar = new TLObject();
                break;
            case -618614392:
                mkcVar = new TLObject();
                break;
            case -608277398:
                mkcVar = new TLObject();
                break;
            case -454524911:
                mkcVar = new dlc();
                break;
            case -372860542:
                mkcVar = new TLObject();
                break;
            case -283684427:
                mkcVar = new TLObject();
                break;
            case -248793375:
                mkcVar = new TLObject();
                break;
            case -229005301:
                mkcVar = new qkc();
                break;
            case 52401552:
                mkcVar = new olc();
                break;
            case 145955919:
                mkcVar = new jkc();
                break;
            case 158018284:
                mkcVar = new TLObject();
                break;
            case 242108356:
                mkcVar = new ekc();
                break;
            case 319588707:
                mkcVar = new olc();
                break;
            case 324435594:
                mkcVar = new TLObject();
                break;
            case 370236054:
                ?? tLObject = new TLObject();
                tLObject.articles = new ArrayList<>();
                mkcVar = tLObject;
                break;
            case 391759200:
                mkcVar = new TLObject();
                break;
            case 504660880:
                mkcVar = new TLObject();
                break;
            case 534181569:
                mkcVar = new glc();
                break;
            case 638843030:
                mkcVar = new ekc();
                break;
            case 641563686:
                mkcVar = new TLObject();
                break;
            case 690781161:
                mkcVar = new qkc();
                break;
            case 834148991:
                mkcVar = new TLObject();
                break;
            case 864221827:
                ?? tLObject2 = new TLObject();
                tLObject2.blocks = new ArrayList<>();
                mkcVar = tLObject2;
                break;
            case 955923363:
                mkcVar = new TLObject();
                break;
            case 972174080:
                mkcVar = new TLObject();
                break;
            case 978896884:
                mkcVar = new TL_iv.pageBlockList_layer82();
                break;
            case 1009361890:
                mkcVar = new TLObject();
                break;
            case 1029399794:
                mkcVar = new TLObject();
                break;
            case 1182402406:
                mkcVar = new TLObject();
                break;
            case 1216809369:
                mkcVar = new TLObject();
                break;
            case 1329878739:
                mkcVar = new TLObject();
                break;
            case 1464557951:
                mkcVar = new TLObject();
                break;
            case 1493699616:
                mkcVar = new TLObject();
                break;
            case 1705048653:
                mkcVar = new jkc();
                break;
            case 1724999435:
                mkcVar = new TLObject();
                break;
            case 1743204781:
                mkcVar = new TLObject();
                break;
            case 1747599785:
                mkcVar = new TLObject();
                break;
            case 1835270936:
                mkcVar = new hkc();
                break;
            case 1890305021:
                mkcVar = new TLObject();
                break;
            case 1987480557:
                mkcVar = new mkc();
                break;
            case 2089805750:
                mkcVar = new TLObject();
                break;
            default:
                mkcVar = null;
                break;
        }
        return (wjc) TLObject.TLdeserialize("PageBlock", mkcVar, inputSerializedData, i, z);
    }
}
