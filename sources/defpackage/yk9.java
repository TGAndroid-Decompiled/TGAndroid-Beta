package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;
public final class yk9 implements znd {
    public final byte a;
    public final String b;

    public yk9(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return "<" + this.b + '>';
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.b;
        ContentResolver contentResolver = zld.g.getContentResolver();
        Uri uri = gxf.a;
        synchronized (gxf.class) {
            gxf.c(contentResolver);
            obj = gxf.k;
        }
        HashMap hashMap = gxf.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) gxf.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = gxf.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (gxf.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!gxf.d.matcher(b).matches()) {
                    Log.w("Gservices", o40.k("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                gxf.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            gxf.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }
}
