package defpackage;

import java.util.List;
import org.json.JSONObject;
public final class xj1 extends lqb implements lx4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public xj1(Object obj, Object obj2, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                xj1 xj1Var = new xj1((yj1) obj2, wy2Var, (byte) 0);
                xj1Var.c = obj;
                return xj1Var;
            case 1:
                xj1 xj1Var2 = new xj1((yj1) obj2, wy2Var, (byte) 1);
                xj1Var2.c = obj;
                return xj1Var2;
            case 2:
                xj1 xj1Var3 = new xj1((lea) obj2, wy2Var, (byte) 2);
                xj1Var3.c = obj;
                return xj1Var3;
            case 3:
                xj1 xj1Var4 = new xj1((List) obj2, wy2Var, (byte) 3);
                xj1Var4.c = obj;
                return xj1Var4;
            case 4:
                return new xj1((lx4) this.c, (l83) obj2, wy2Var, (byte) 4);
            case 5:
                xj1 xj1Var5 = new xj1((pa3) obj2, wy2Var, (byte) 5);
                xj1Var5.c = obj;
                return xj1Var5;
            case 6:
                return new xj1((e26) this.c, (xw4) obj2, wy2Var, (byte) 6);
            case 7:
                xj1 xj1Var6 = new xj1((xj9) obj2, wy2Var, (byte) 7);
                xj1Var6.c = obj;
                return xj1Var6;
            default:
                xj1 xj1Var7 = new xj1((gr4) obj2, wy2Var, (byte) 8);
                xj1Var7.c = obj;
                return xj1Var7;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        switch (b) {
            case 0:
                return ((xj1) create((vy8) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 1:
                return ((xj1) create((gr4) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 2:
                return ((xj1) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 3:
                return ((xj1) create((s93) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 4:
                return ((xj1) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 5:
                return ((xj1) create((ua7) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 6:
                return ((xj1) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 7:
                return ((xj1) create((JSONObject) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            default:
                return ((xj1) create(obj, (wy2) obj2)).invokeSuspend(a8fVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public xj1(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = obj;
    }
}
