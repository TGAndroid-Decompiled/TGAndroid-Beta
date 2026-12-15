package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class xnd extends dmd {
    public final Object i;
    public String j;
    public are k;

    public xnd(en9 en9Var, String str, are areVar) {
        super(en9Var, str, areVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        are areVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    are g = are.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                areVar = this.k;
            }
            return areVar;
        } catch (IOException | IllegalArgumentException unused) {
            String str2 = this.b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + str2.length() + 27);
            sb.append("Invalid byte[] value for ");
            sb.append(str2);
            sb.append(": ");
            sb.append(str);
            Log.e("PhenotypeFlag", sb.toString());
            return null;
        }
    }
}
