package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public abstract class wsb extends TLObject {
    public TL_bots.botAppSettings app_settings;
    public ArrayList<tsb> commands = new ArrayList<>();
    public String description;
    public TLRPC.Document description_document;
    public TLRPC.Photo description_photo;
    public int flags;
    public boolean has_preview_medias;
    public rtb menu_button;
    public String privacy_policy_url;
    public long user_id;
    public TL_bots.BotVerifierSettings verifier_settings;

    public static wsb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject wsbVar;
        switch (i) {
            case -2109505932:
                wsbVar = new wsb();
                break;
            case -1892676777:
                wsbVar = new wsb();
                break;
            case -1729618630:
                wsbVar = new TL_bots.TL_botInfo_layer131();
                break;
            case -1154598962:
                wsbVar = new TL_bots.TL_botInfoEmpty_layer48();
                break;
            case -468280483:
                wsbVar = new TL_bots.TL_botInfo_layer140();
                break;
            case 164583517:
                wsbVar = new TL_bots.TL_botInfo_layer48();
                break;
            case 460632885:
                wsbVar = new TL_bots.TL_botInfo_layer139();
                break;
            case 912290611:
                wsbVar = new wsb();
                break;
            case 1300890265:
                wsbVar = new wsb();
                break;
            default:
                wsbVar = null;
                break;
        }
        return (wsb) TLObject.TLdeserialize("BotInfo", wsbVar, inputSerializedData, i, z);
    }
}
