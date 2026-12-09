package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
public final class wh7 extends k81 {
    public final xi7 e;

    public wh7(xi7 xi7Var) {
        this.e = xi7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, zkc zkcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new sh7(i, (f) zkcVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, j81 j81Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new th7(j81Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        ml7.a0(i).a.b(new v23(i, (TLRPC.messages_AvailableEffects) obj2, (byte) 28));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.a4.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}
