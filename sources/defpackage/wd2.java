package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class wd2 implements RequestDelegate {
    public final byte a;
    public final be2 b;

    public wd2(be2 be2Var, byte b) {
        this.a = b;
        this.b = be2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final be2 be2Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                be2 be2Var2 = be2Var;
                                be2Var2.N = elapsedRealtime;
                                be2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    ye7.t1(be2Var2.C.a).k4(groupparticipants.users, false);
                                    ye7.t1(be2Var2.C.a).d4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = be2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (f21.a) {
                                            b10.q(be2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        op7.f(be2Var2.C.a).k(166, Long.valueOf(be2Var2.c), Long.valueOf(be2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                be2 be2Var3 = be2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    be2Var3.b = groupcall.call;
                                    ye7.t1(be2Var3.C.a).k4(groupcall.users, false);
                                    ye7.t1(be2Var3.C.a).d4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    be2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                be2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                be2Var.getClass();
                if (tLObject != null) {
                    ye7.t1(be2Var.C.a).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 2:
                be2Var.getClass();
                if (tLObject != null) {
                    ye7.t1(be2Var.C.a).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                be2Var.getClass();
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                be2 be2Var2 = be2Var;
                                be2Var2.N = elapsedRealtime;
                                be2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    ye7.t1(be2Var2.C.a).k4(groupparticipants.users, false);
                                    ye7.t1(be2Var2.C.a).d4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = be2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (f21.a) {
                                            b10.q(be2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        op7.f(be2Var2.C.a).k(166, Long.valueOf(be2Var2.c), Long.valueOf(be2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                be2 be2Var3 = be2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    be2Var3.b = groupcall.call;
                                    ye7.t1(be2Var3.C.a).k4(groupcall.users, false);
                                    ye7.t1(be2Var3.C.a).d4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    be2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                be2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
