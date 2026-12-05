package defpackage;

import java.util.Comparator;
import org.telegram.tgnet.tl.TL_stars;
public final class wi9 implements Comparator {
    public final byte a;
    public final ek9 b;

    public wi9(ek9 ek9Var, byte b) {
        this.a = b;
        this.b = ek9Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ek9 ek9Var = this.b;
        switch (b) {
            case 0:
                vj9 vj9Var = ek9Var.e;
                Integer num = (Integer) vj9Var.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                Integer num2 = (Integer) vj9Var.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                if (num == null) {
                    return 1;
                }
                if (num2 == null) {
                    return -1;
                }
                return num2.intValue() - num.intValue();
            case 1:
                vj9 vj9Var2 = ek9Var.e;
                Integer num3 = (Integer) vj9Var2.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                Integer num4 = (Integer) vj9Var2.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                if (num3 == null) {
                    return 1;
                }
                if (num4 == null) {
                    return -1;
                }
                return num4.intValue() - num3.intValue();
            default:
                vj9 vj9Var3 = ek9Var.e;
                Integer num5 = (Integer) vj9Var3.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                Integer num6 = (Integer) vj9Var3.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                if (num5 == null) {
                    return 1;
                }
                if (num6 == null) {
                    return -1;
                }
                return num6.intValue() - num5.intValue();
        }
    }
}
