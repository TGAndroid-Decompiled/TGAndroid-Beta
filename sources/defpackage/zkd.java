package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class zkd extends TLObject {
    public int date;
    public eld intermediate_state;
    public int pts;
    public int seq;
    public eld state;
    public ArrayList<TLRPC.ForumTopic> topics;
    public ArrayList<TLRPC.Message> new_messages = new ArrayList<>();
    public ArrayList<h2c> new_encrypted_messages = new ArrayList<>();
    public ArrayList<rvc> other_updates = new ArrayList<>();
    public ArrayList<bxb> chats = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();
}
