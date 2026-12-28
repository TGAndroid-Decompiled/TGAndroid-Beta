package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ypa implements ky2 {
    public final TLRPC.TL_messageMediaPoll a;
    public final TLRPC.PollAnswer b;
    public final od2 c;
    public final dqa d;

    public ypa(dqa dqaVar, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, od2 od2Var) {
        this.d = dqaVar;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = od2Var;
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final boolean C1() {
        return false;
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final void H1() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        vfa.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean J0(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void S() {
        vfa.B(this.d.a).v0(this.c.getMessageObject(), null, null);
    }

    @Override
    public final String Z0(boolean z) {
        return null;
    }

    @Override
    public final long a() {
        return this.d.c.s.c1;
    }

    @Override
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll g() {
        return this.a;
    }

    @Override
    public final boolean i(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final Boolean j2(TLRPC.Document document) {
        return null;
    }

    @Override
    public final g16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean m2() {
        return true;
    }

    @Override
    public final boolean n0() {
        return true;
    }

    @Override
    public final TLRPC.PollAnswer o() {
        return this.b;
    }

    @Override
    public final boolean q() {
        return true;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean v(int i) {
        return false;
    }

    @Override
    public final void y(x7c x7cVar, boolean z) {
        dqa dqaVar = this.d;
        eqa eqaVar = dqaVar.c;
        if (x7cVar != null && eqaVar.s.getContext() != null) {
            ?? tLObject = new TLObject();
            tLObject.access_hash = x7cVar.access_hash;
            tLObject.id = x7cVar.id;
            tcb tcbVar = new tcb(eqaVar.s.getContext(), eqaVar.s.k1, tLObject, null, null, dqaVar.b);
            tcbVar.j0 = true;
            tcbVar.h = true;
            tcbVar.b2 = z;
            tcbVar.show();
        }
    }

    @Override
    public final xa7 z0() {
        return this.c.getMessageObject();
    }

    @Override
    public final void T1() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void B(String str) {
    }

    @Override
    public final void E0(TLRPC.Document document) {
    }

    @Override
    public final void G(TLRPC.Document document) {
    }

    @Override
    public final void M(TLRPC.Document document) {
    }

    @Override
    public final void X0(TLRPC.Document document) {
    }

    @Override
    public final void c2(String str) {
    }

    @Override
    public final void g0(TLRPC.Document document) {
    }

    @Override
    public final void h1(TLRPC.Document document) {
    }

    @Override
    public final void q1(ofa ofaVar) {
    }

    @Override
    public final void u0(String str) {
    }

    @Override
    public final void j0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void w1(Object obj, Object obj2) {
    }

    @Override
    public final void C(CharSequence charSequence, String str, av1 av1Var) {
    }

    @Override
    public final void q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
