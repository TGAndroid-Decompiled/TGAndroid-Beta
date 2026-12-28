package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public abstract class zrc extends TLObject {
    public boolean blocked;
    public boolean blocked_my_stories_from;
    public int date;
    public TLRPC.Message message;
    public cic peer_id;
    public TLRPC.Reaction reaction;
    public TL_stories.StoryItem story;
    public long user_id;

    public static zrc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1870436597) {
            if (i != -1329730875) {
                if (i != -1116418231) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (zrc) TLObject.TLdeserialize("StoryView", tLObject, inputSerializedData, i, z);
    }
}
