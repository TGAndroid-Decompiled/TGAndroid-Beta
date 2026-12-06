package defpackage;

import java.util.Collection;
import java.util.List;
public final class yy4 {
    public final List a;
    public final boolean b;

    public yy4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                List<l43> list2 = list;
                int i = 0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (l43 l43Var : list2) {
                        if ((l43Var instanceof az4) && (i = i + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                if (i > 0 && i != this.a.size()) {
                    eg6.i("Digital Credential Option cannot be used with other credential option.");
                    throw null;
                }
                for (l43 l43Var2 : this.a) {
                }
                return;
            }
            return;
        }
        eg6.i("credentialOptions should not be empty");
        throw null;
    }
}
