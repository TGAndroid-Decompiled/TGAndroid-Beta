package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public abstract class xhd extends TLObject {
    public int count;
    public int flags;
    public int forwards_count;
    public int reactions_count;
    public int views_count;
    public ArrayList<zrc> views = new ArrayList<>();
    public ArrayList<tub> chats = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();
    public String next_offset = "";

    public static xhd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_storyViewsList_layer167;
        if (i != 1189722604) {
            if (i != 1507299269) {
                tL_storyViewsList_layer167 = null;
            } else {
                tL_storyViewsList_layer167 = new xhd();
            }
        } else {
            tL_storyViewsList_layer167 = new TL_stories.TL_storyViewsList_layer167();
        }
        return (xhd) TLObject.TLdeserialize("stories.StoryViewsList", tL_storyViewsList_layer167, inputSerializedData, i, z);
    }
}
