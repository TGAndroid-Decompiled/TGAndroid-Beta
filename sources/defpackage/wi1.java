package defpackage;

import java.util.List;
import org.json.JSONObject;
public final class wi1 extends blb implements gu4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public wi1(Object obj, Object obj2, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                wi1 wi1Var = new wi1((xi1) obj2, dy2Var, (byte) 0);
                wi1Var.c = obj;
                return wi1Var;
            case 1:
                wi1 wi1Var2 = new wi1((xi1) obj2, dy2Var, (byte) 1);
                wi1Var2.c = obj;
                return wi1Var2;
            case 2:
                wi1 wi1Var3 = new wi1((k9a) obj2, dy2Var, (byte) 2);
                wi1Var3.c = obj;
                return wi1Var3;
            case 3:
                wi1 wi1Var4 = new wi1((List) obj2, dy2Var, (byte) 3);
                wi1Var4.c = obj;
                return wi1Var4;
            case 4:
                return new wi1((gu4) this.c, (q73) obj2, dy2Var, (byte) 4);
            case 5:
                wi1 wi1Var5 = new wi1((u93) obj2, dy2Var, (byte) 5);
                wi1Var5.c = obj;
                return wi1Var5;
            case 6:
                return new wi1((cy5) this.c, (st4) obj2, dy2Var, (byte) 6);
            case 7:
                wi1 wi1Var6 = new wi1((ue9) obj2, dy2Var, (byte) 7);
                wi1Var6.c = obj;
                return wi1Var6;
            default:
                wi1 wi1Var7 = new wi1((mo4) obj2, dy2Var, (byte) 8);
                wi1Var7.c = obj;
                return wi1Var7;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = lec.a;
        switch (b) {
            case 0:
                return ((wi1) create((lt8) obj, (dy2) obj2)).invokeSuspend(lecVar);
            case 1:
                return ((wi1) create((mo4) obj, (dy2) obj2)).invokeSuspend(lecVar);
            case 2:
                return ((wi1) create((yy2) obj, (dy2) obj2)).invokeSuspend(lecVar);
            case 3:
                return ((wi1) create((x83) obj, (dy2) obj2)).invokeSuspend(lecVar);
            case 4:
                return ((wi1) create((yy2) obj, (dy2) obj2)).invokeSuspend(lecVar);
            case 5:
                return ((wi1) create((o67) obj, (dy2) obj2)).invokeSuspend(lecVar);
            case 6:
                return ((wi1) create((yy2) obj, (dy2) obj2)).invokeSuspend(lecVar);
            case 7:
                return ((wi1) create((JSONObject) obj, (dy2) obj2)).invokeSuspend(lecVar);
            default:
                return ((wi1) create(obj, (dy2) obj2)).invokeSuspend(lecVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public wi1(Object obj, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.d = obj;
    }
}
