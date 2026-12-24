package defpackage;

import java.util.Collection;
import java.util.List;
public final class y45 {
    public final List a;
    public final boolean b;

    public y45(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                List<l73> list2 = list;
                int i = 0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (l73 l73Var : list2) {
                        if ((l73Var instanceof a55) && (i = i + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                if (i > 0 && i != this.a.size()) {
                    wo6.j("Digital Credential Option cannot be used with other credential option.");
                    throw null;
                }
                for (l73 l73Var2 : this.a) {
                }
                return;
            }
            return;
        }
        wo6.j("credentialOptions should not be empty");
        throw null;
    }
}
