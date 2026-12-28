package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class wdd extends TLObject {
    public int first_after_posts;
    public int flags;
    public int posts_between;
    public ArrayList<bpc> messages = new ArrayList<>();
    public ArrayList<tub> chats = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();

    public static wdd a(InputSerializedData inputSerializedData, int i, boolean z) {
        wdd wddVar;
        if (i != -1700475233) {
            if (i != -2464403) {
                if (i != 406407439) {
                    wddVar = null;
                } else {
                    wddVar = new wdd();
                }
            } else {
                wddVar = new wdd();
            }
        } else {
            wddVar = new wdd();
        }
        return (wdd) TLObject.TLdeserialize("messages.SponsoredMessages", wddVar, inputSerializedData, i, z);
    }
}
