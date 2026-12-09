package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yk4 extends fse {
    public final dl4 a;

    public yk4(dl4 dl4Var) {
        this.a = dl4Var;
    }

    @Override
    public final boolean b(int i, int i2) {
        dl4 dl4Var = this.a;
        bl4 bl4Var = (bl4) dl4Var.h3.get(i);
        bl4 bl4Var2 = (bl4) dl4Var.g3.get(i2);
        if (bl4Var.b(bl4Var2)) {
            byte b = bl4Var.d;
            if (b == 4) {
                TLObject tLObject = bl4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    TLObject tLObject2 = bl4Var2.f;
                    if (tLObject2 instanceof TLRPC.User) {
                        if (((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (tLObject instanceof TLRPC.Chat) {
                    TLObject tLObject3 = bl4Var2.f;
                    if ((tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (b == 6) {
                return bl4Var.c.equals(bl4Var2.c);
            } else {
                if (b == 7) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override
    public final int c() {
        return this.a.g3.size();
    }

    @Override
    public final int d() {
        return this.a.h3.size();
    }
}
