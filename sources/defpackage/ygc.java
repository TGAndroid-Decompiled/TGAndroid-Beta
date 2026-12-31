package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class ygc extends TLObject {
    public boolean can_see_list;
    public int flags;
    public boolean min;
    public boolean reactions_as_tags;
    public ArrayList<rqc> results = new ArrayList<>();
    public ArrayList<rgc> recent_reactions = new ArrayList<>();
    public ArrayList<dhc> top_reactors = new ArrayList<>();

    public static ygc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_messageReactions_layer137;
        switch (i) {
            case -1199954735:
                tL_messageReactions_layer137 = new TLRPC.TL_messageReactions_layer137();
                break;
            case 142306870:
                tL_messageReactions_layer137 = new ygc();
                break;
            case 171155211:
                tL_messageReactions_layer137 = new ygc();
                break;
            case 1328256121:
                tL_messageReactions_layer137 = new ygc();
                break;
            default:
                tL_messageReactions_layer137 = null;
                break;
        }
        return (ygc) TLObject.TLdeserialize("MessageReactions", tL_messageReactions_layer137, inputSerializedData, i, z);
    }
}
