package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class y1d extends TLObject {
    public long chat_id;
    public int date;
    public int flags;
    public long from_id;
    public zhc fwd_from;
    public int id;
    public boolean media_unread;
    public boolean mentioned;
    public String message;
    public boolean out;
    public int pts;
    public int pts_count;
    public TLRPC.MessageReplyHeader reply_to;
    public int seq;
    public int seq_start;
    public boolean silent;
    public int ttl_period;
    public rvc update;
    public long user_id;
    public long via_bot_id;
    public ArrayList<rvc> updates = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();
    public ArrayList<bxb> chats = new ArrayList<>();
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();

    public static y1d a(InputSerializedData inputSerializedData, int i, boolean z) {
        y1d y1dVar;
        switch (i) {
            case -1877614335:
                y1dVar = new y1d();
                break;
            case -484987010:
                y1dVar = new y1d();
                break;
            case 826001400:
                y1dVar = new y1d();
                break;
            case 1299050149:
                y1dVar = new y1d();
                break;
            case 1918567619:
                y1dVar = new y1d();
                break;
            case 1957577280:
                y1dVar = new y1d();
                break;
            case 2027216577:
                y1dVar = new y1d();
                break;
            default:
                y1dVar = null;
                break;
        }
        return (y1d) TLObject.TLdeserialize("Updates", y1dVar, inputSerializedData, i, z);
    }
}
