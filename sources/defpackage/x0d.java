package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class x0d extends TLObject {
    public int forwards_count;
    public boolean has_viewers;
    public int paid_unlocks_count;
    public int reactions_count;
    public int views_count;
    public ArrayList<rqc> reactions = new ArrayList<>();
    public ArrayList<dhc> top_reactors = new ArrayList<>();
    public ArrayList<Long> recent_viewers = new ArrayList<>();

    public static x0d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject x0dVar;
        switch (i) {
            case -1923523370:
                x0dVar = new x0d();
                break;
            case -968094825:
                x0dVar = new z0d((byte) 1);
                break;
            case -748199729:
                x0dVar = new z0d((byte) 0);
                break;
            case 1348157045:
                x0dVar = new x0d();
                break;
            default:
                x0dVar = null;
                break;
        }
        return (x0d) TLObject.TLdeserialize("StoryViews", x0dVar, inputSerializedData, i, z);
    }
}
