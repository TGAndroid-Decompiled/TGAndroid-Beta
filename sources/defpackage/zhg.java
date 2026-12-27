package defpackage;

import android.content.Context;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import com.google.mlkit.nl.languageid.bundled.internal.ThickLanguageIdentifier;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class zhg extends kv2 {
    public ThickLanguageIdentifier d;
    public final Context e;
    public final yff f;

    public zhg(Context context, yff yffVar) {
        super((byte) 1);
        this.e = context;
        this.f = yffVar;
        yffVar.getClass();
    }

    @Override
    public final void h() {
        g4h.k(Thread.currentThread().equals(((AtomicReference) ((mq4) this.a).d).get()));
        if (this.d == null) {
            this.f.getClass();
            ThickLanguageIdentifier thickLanguageIdentifier = new ThickLanguageIdentifier(this.e);
            this.d = thickLanguageIdentifier;
            thickLanguageIdentifier.b();
        }
    }

    @Override
    public final void l() {
        g4h.k(Thread.currentThread().equals(((AtomicReference) ((mq4) this.a).d).get()));
        ThickLanguageIdentifier thickLanguageIdentifier = this.d;
        if (thickLanguageIdentifier != null) {
            thickLanguageIdentifier.c();
            this.d = null;
        }
    }

    public final String u(String str) {
        String str2;
        if (this.d == null) {
            h();
        }
        if (!str.isEmpty()) {
            ThickLanguageIdentifier thickLanguageIdentifier = this.d;
            g4h.h(thickLanguageIdentifier);
            ArrayList a = thickLanguageIdentifier.a(str);
            int size = a.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = a.get(i);
                    i++;
                    IdentifiedLanguage identifiedLanguage = (IdentifiedLanguage) obj;
                    if (!"unknown".equals(identifiedLanguage.a)) {
                        str2 = identifiedLanguage.a;
                        break;
                    }
                } else {
                    str2 = "";
                    break;
                }
            }
            if (str2.isEmpty()) {
                return "und";
            }
            if ("iw".equals(str2)) {
                return "he";
            }
            return str2;
        }
        return "und";
    }
}
