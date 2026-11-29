package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
public final class yd7 extends b81 {
    public final ye7 e;

    public yd7(ye7 ye7Var) {
        this.e = ye7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, kfc kfcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.c(new ud7(i, (f) kfcVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, a81 a81Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new vd7(a81Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        nh7.a0(i).a.c(new om3(i, (TLRPC.messages_AvailableEffects) obj2, (byte) 26));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.Y3.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}
