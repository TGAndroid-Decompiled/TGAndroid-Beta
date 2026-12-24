package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public final class vv7 implements Runnable {
    public final byte a;
    public final wv7 b;

    public vv7(wv7 wv7Var, byte b) {
        this.a = b;
        this.b = wv7Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        wv7 wv7Var = this.b;
        switch (b) {
            case 0:
                wv7Var.f = null;
                Utilities.e.b(new im7(wv7Var, new ArrayList(wv7Var.b.entrySet()), (byte) 21));
                return;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = wv7Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        if (serializedData.readInt32(false) == 1) {
                            i = serializedData.readInt32(false);
                        } else {
                            i = 0;
                        }
                        for (int i2 = 0; i2 < i; i2++) {
                            String readString = serializedData.readString(false);
                            ?? obj = new Object();
                            obj.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            obj.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, obj);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                bm.g3(new im7(wv7Var, linkedHashMap, (byte) 22));
                return;
        }
    }
}
