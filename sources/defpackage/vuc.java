package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class vuc extends TLObject {
    public int forwards_count;
    public boolean has_viewers;
    public int reactions_count;
    public int views_count;
    public ArrayList<TLRPC.ReactionCount> reactions = new ArrayList<>();
    public ArrayList<lic> top_reactors = new ArrayList<>();
    public ArrayList<Long> recent_viewers = new ArrayList<>();

    public static vuc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject vucVar;
        switch (i) {
            case -1923523370:
                vucVar = new vuc();
                break;
            case -968094825:
                vucVar = new xuc((byte) 1);
                break;
            case -748199729:
                vucVar = new xuc((byte) 0);
                break;
            case 526971393:
                vucVar = new vuc();
                break;
            default:
                vucVar = null;
                break;
        }
        return (vuc) TLObject.TLdeserialize("StoryViews", vucVar, inputSerializedData, i, z);
    }
}
