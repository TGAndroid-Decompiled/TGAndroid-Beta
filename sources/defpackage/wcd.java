package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class wcd extends TLObject {
    public ArrayList<ksb> effects = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    public static wcd a(InputSerializedData inputSerializedData, int i, boolean z) {
        wcd wcdVar;
        if (i != -1109696146) {
            if (i != -772957605) {
                wcdVar = null;
            } else {
                wcdVar = new wcd();
            }
        } else {
            wcdVar = new wcd();
        }
        return (wcd) TLObject.TLdeserialize("messages.AvailableEffects", wcdVar, inputSerializedData, i, z);
    }
}
