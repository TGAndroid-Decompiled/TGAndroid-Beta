package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class yld extends ekd {
    public final Object i;
    public String j;
    public bpe k;

    public yld(kv9 kv9Var, String str, bpe bpeVar) {
        super(kv9Var, str, bpeVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        bpe bpeVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    bpe g = bpe.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                bpeVar = this.k;
            }
            return bpeVar;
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
