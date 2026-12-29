package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public final class y89 {
    public static final y89[] f = new y89[4];
    public final int a;
    public krc b;
    public boolean c;
    public boolean d;
    public final ArrayList e = new ArrayList();

    public y89(int i) {
        this.a = i;
        String string = mk7.w1(i).d4.getString("qrBackdrops", null);
        if (!TextUtils.isEmpty(string)) {
            try {
                SerializedData serializedData = new SerializedData(Utilities.w(string));
                jrc a = jrc.a(serializedData, serializedData.readInt32(false), false);
                if (a instanceof krc) {
                    this.b = (krc) a;
                }
                serializedData.cleanup();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }
}
