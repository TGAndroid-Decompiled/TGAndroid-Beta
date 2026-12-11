package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
public final class y0a extends x0a {
    public byte d;

    public static y0a d(String str, SharedPreferences sharedPreferences) {
        ?? x0aVar = new x0a();
        x0aVar.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        x0aVar.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        x0aVar.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return x0aVar;
    }

    @Override
    public final void b() {
        super.b();
        k7f.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(jh6.M0(2131745576, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(jh6.M0(2131745569, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(am.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(jh6.M0(2131745577, null));
        }
        LongSparseArray l = djc.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(jh6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}
