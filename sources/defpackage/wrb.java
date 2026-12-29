package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class wrb extends TLObject {
    public long bot_id;
    public int flags;
    public boolean has_settings;
    public boolean inactive;
    public boolean request_write_access;
    public String short_name;
    public boolean show_in_attach_menu;
    public boolean show_in_side_menu;
    public boolean side_menu_disclaimer_needed;
    public ArrayList<gsb> peer_types = new ArrayList<>();
    public ArrayList<yrb> icons = new ArrayList<>();

    public static wrb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_attachMenuBot_layer162;
        if (i != -928371502) {
            if (i != -653423106) {
                if (i != -381896846) {
                    tL_attachMenuBot_layer162 = null;
                } else {
                    tL_attachMenuBot_layer162 = new wrb();
                }
            } else {
                tL_attachMenuBot_layer162 = new wrb();
            }
        } else {
            tL_attachMenuBot_layer162 = new TLRPC.TL_attachMenuBot_layer162();
        }
        return (wrb) TLObject.TLdeserialize("AttachMenuBot", tL_attachMenuBot_layer162, inputSerializedData, i, z);
    }
}
