package defpackage;

import java.util.List;
import org.json.JSONObject;
public final class wj1 extends dob implements kx4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public wj1(Object obj, Object obj2, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                wj1 wj1Var = new wj1((xj1) obj2, uy2Var, (byte) 0);
                wj1Var.c = obj;
                return wj1Var;
            case 1:
                wj1 wj1Var2 = new wj1((xj1) obj2, uy2Var, (byte) 1);
                wj1Var2.c = obj;
                return wj1Var2;
            case 2:
                wj1 wj1Var3 = new wj1((rca) obj2, uy2Var, (byte) 2);
                wj1Var3.c = obj;
                return wj1Var3;
            case 3:
                wj1 wj1Var4 = new wj1((List) obj2, uy2Var, (byte) 3);
                wj1Var4.c = obj;
                return wj1Var4;
            case 4:
                return new wj1((kx4) this.c, (k83) obj2, uy2Var, (byte) 4);
            case 5:
                wj1 wj1Var5 = new wj1((oa3) obj2, uy2Var, (byte) 5);
                wj1Var5.c = obj;
                return wj1Var5;
            case 6:
                return new wj1((d26) this.c, (ww4) obj2, uy2Var, (byte) 6);
            case 7:
                wj1 wj1Var6 = new wj1((fi9) obj2, uy2Var, (byte) 7);
                wj1Var6.c = obj;
                return wj1Var6;
            default:
                wj1 wj1Var7 = new wj1((fr4) obj2, uy2Var, (byte) 8);
                wj1Var7.c = obj;
                return wj1Var7;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        switch (b) {
            case 0:
                return ((wj1) create((ex8) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 1:
                return ((wj1) create((fr4) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 2:
                return ((wj1) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 3:
                return ((wj1) create((r93) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 4:
                return ((wj1) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 5:
                return ((wj1) create((o97) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 6:
                return ((wj1) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 7:
                return ((wj1) create((JSONObject) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            default:
                return ((wj1) create(obj, (uy2) obj2)).invokeSuspend(j4fVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public wj1(Object obj, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.d = obj;
    }
}
