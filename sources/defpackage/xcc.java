package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
public final class xcc extends wcc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.button_id = inputSerializedData.readInt32(z);
        bnc a = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        ArrayList<bnc> arrayList = new ArrayList<>(1);
        arrayList.add(a);
        this.peers = arrayList;
    }
}
