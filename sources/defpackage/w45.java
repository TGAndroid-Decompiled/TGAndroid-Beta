package defpackage;

import java.util.Collection;
import java.util.List;
public final class w45 {
    public final List a;
    public final boolean b;

    public w45(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                List<j73> list2 = list;
                int i = 0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (j73 j73Var : list2) {
                        if ((j73Var instanceof y45) && (i = i + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                if (i > 0 && i != this.a.size()) {
                    to6.k("Digital Credential Option cannot be used with other credential option.");
                    throw null;
                }
                for (j73 j73Var2 : this.a) {
                }
                return;
            }
            return;
        }
        to6.k("credentialOptions should not be empty");
        throw null;
    }
}
