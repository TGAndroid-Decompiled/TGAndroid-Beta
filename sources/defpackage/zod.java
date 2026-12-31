package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class zod extends TLObject {
    public int first_after_posts;
    public int flags;
    public int posts_between;
    public ArrayList<cwc> messages = new ArrayList<>();
    public ArrayList<iqb> chats = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    public static zod a(InputSerializedData inputSerializedData, int i, boolean z) {
        zod zodVar;
        if (i != -1700475233) {
            if (i != -2464403) {
                if (i != 406407439) {
                    zodVar = null;
                } else {
                    zodVar = new zod();
                }
            } else {
                zodVar = new zod();
            }
        } else {
            zodVar = new zod();
        }
        return (zod) TLObject.TLdeserialize("messages.SponsoredMessages", zodVar, inputSerializedData, i, z);
    }
}
