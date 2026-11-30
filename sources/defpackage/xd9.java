package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class xd9 extends nx0 {
    public static final int v1 = 0;
    public final kr1 l1;
    public final Paint m1;
    public int n1;
    public final boolean o1;
    public final boolean p1;
    public final boolean q1;
    public final ArrayList r1;
    public final byte[] s1;
    public final long t1;
    public sd9 u1;

    public xd9(boolean z, Context context, kqb kqbVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, kqbVar, context, true);
        Paint paint = new Paint(1);
        this.m1 = paint;
        this.o1 = z;
        this.r1 = arrayList;
        this.p1 = z2;
        this.q1 = z3;
        this.s1 = bArr;
        this.t1 = j;
        int i = pqb.h5;
        paint.setColor(pqb.v0(i, kqbVar));
        L(i);
        this.n1 = this.H0;
        this.Q0 = true;
        this.R0 = true;
        this.b = new rd9(this, context);
        kr1 kr1Var = new kr1((byte) 7, context, this);
        this.l1 = kr1Var;
        int i2 = this.u0;
        kr1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(kr1Var, que.e(-1, -1, 119));
        kr1Var.setAdapter(new bn0((byte) 5, context, this));
        if (arrayList == null && bArr == null) {
            if (z) {
                J0(null);
            } else {
                K0(null);
            }
        }
    }

    public static void E0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final e31 e31Var, final kqb kqbVar, byte[] bArr, String str, final gfc gfcVar) {
        TLRPC.TL_messages_report tL_messages_report;
        if (context != null) {
            final boolean[] zArr = {false};
            String str2 = "";
            if (z) {
                TL_stories.TL_stories_report tL_stories_report = new TL_stories.TL_stories_report();
                tL_stories_report.peer = ce7.s1(i).j1(j);
                tL_stories_report.id.addAll(arrayList);
                tL_stories_report.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tL_stories_report.message = str2;
                tL_messages_report = tL_stories_report;
            } else if (z2) {
                TL_ephemeral.TL_reportMessage tL_reportMessage = new TL_ephemeral.TL_reportMessage();
                tL_reportMessage.peer = ce7.s1(i).j1(j);
                if (!arrayList.isEmpty()) {
                    tL_reportMessage.id = ((Integer) arrayList.get(0)).intValue();
                }
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tL_reportMessage.message = str2;
                tL_reportMessage.option = bArr;
                tL_messages_report = tL_reportMessage;
            } else {
                TLRPC.TL_messages_report tL_messages_report2 = new TLRPC.TL_messages_report();
                tL_messages_report2.peer = ce7.s1(i).j1(j);
                tL_messages_report2.id.addAll(arrayList);
                tL_messages_report2.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tL_messages_report2.message = str2;
                tL_messages_report = tL_messages_report2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_report, new hc((byte) 0), new zec() {
                @Override
                public final void a(Object obj, Object obj2) {
                    TLRPC.ReportResult reportResult = (TLRPC.ReportResult) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    boolean z3 = reportResult instanceof TLRPC.TL_reportResultChooseOption;
                    boolean[] zArr2 = zArr;
                    gfc gfcVar2 = gfcVar;
                    if (!z3 && !(reportResult instanceof TLRPC.TL_reportResultAddComment)) {
                        gl.e3(new ld9((byte) 1, gfcVar2, zArr2), 200L);
                        return;
                    }
                    xd9 xd9Var = new xd9(false, context, kqbVar, j, z, z2, arrayList, null);
                    if (z3) {
                        xd9Var.K0((TLRPC.TL_reportResultChooseOption) reportResult);
                    } else if (reportResult instanceof TLRPC.TL_reportResultAddComment) {
                        TLRPC.TL_reportResultAddComment tL_reportResultAddComment = (TLRPC.TL_reportResultAddComment) reportResult;
                        View[] viewPages = xd9Var.l1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof wd9) {
                            ((wd9) view).a(0);
                            xd9Var.b.post(new v19(viewPages, tL_reportResultAddComment, (byte) 15));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof wd9) {
                            ((wd9) view2).a(1);
                        }
                    }
                    xd9Var.u1 = new zm3(zArr2, gfcVar2, e31Var, (byte) 26);
                    xd9Var.n(new ld9((byte) 0, gfcVar2, zArr2));
                    xd9Var.show();
                }
            });
        }
    }

    public static void F0(int i, Context context, e31 e31Var, long j) {
        E0(i, context, j, false, false, new ArrayList(), e31Var, null, new byte[0], null, null);
    }

    public static void G0(long j, e eVar) {
        int currentAccount = eVar.getCurrentAccount();
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        E0(currentAccount, context, j, false, false, new ArrayList(), null, null, new byte[0], null, null);
    }

    public static void H0(cv1 cv1Var, y57 y57Var) {
        int e1;
        int currentAccount = cv1Var.getCurrentAccount();
        Activity parentActivity = cv1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        if (y57.c3(y57Var.k)) {
            e1 = y57Var.P0();
        } else {
            e1 = y57Var.e1();
        }
        E0(currentAccount, parentActivity, y57.B0(y57Var.k), false, y57.c3(y57Var.k), new ArrayList(Collections.singleton(Integer.valueOf(e1))), e31.b0(cv1Var), cv1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void I0(cv1 cv1Var, y57 y57Var, kqb kqbVar) {
        if (cv1Var != null) {
            int currentAccount = cv1Var.getCurrentAccount();
            Activity parentActivity = cv1Var.getParentActivity();
            long a = cv1Var.a();
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = y57Var.R0;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new xr0(parentActivity, kqbVar, a, bArr, cv1Var, y57Var, currentAccount));
        }
    }

    @Override
    public final boolean D() {
        View currentView = this.l1.getCurrentView();
        if (!(currentView instanceof wd9)) {
            return true;
        }
        return !((wd9) currentView).f.canScrollVertically(-1);
    }

    public final void J0(TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption) {
        View[] viewPages = this.l1.getViewPages();
        View view = viewPages[0];
        if (view instanceof wd9) {
            ((wd9) view).a(0);
            this.b.post(new v19(viewPages, tL_channels_sponsoredMessageReportResultChooseOption, (byte) 14));
        }
        View view2 = viewPages[1];
        if (view2 instanceof wd9) {
            ((wd9) view2).a(1);
        }
    }

    public final void K0(TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption) {
        View[] viewPages = this.l1.getViewPages();
        View view = viewPages[0];
        if (view instanceof wd9) {
            ((wd9) view).a(0);
            this.b.post(new v19(viewPages, tL_reportResultChooseOption, (byte) 13));
        }
        View view2 = viewPages[1];
        if (view2 instanceof wd9) {
            ((wd9) view2).a(1);
        }
    }

    public final void L0(CharSequence charSequence, byte[] bArr, String str) {
        TLRPC.TL_messages_report tL_messages_report;
        if (this.o1) {
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            tL_messages_reportSponsoredMessage.random_id = this.s1;
            tL_messages_reportSponsoredMessage.option = bArr;
            tL_messages_report = tL_messages_reportSponsoredMessage;
        } else {
            boolean z = this.p1;
            String str2 = "";
            long j = this.t1;
            ArrayList arrayList = this.r1;
            if (z) {
                TL_stories.TL_stories_report tL_stories_report = new TL_stories.TL_stories_report();
                tL_stories_report.peer = ce7.s1(this.a).j1(j);
                if (arrayList != null) {
                    tL_stories_report.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                tL_stories_report.message = str2;
                tL_stories_report.option = bArr;
                tL_messages_report = tL_stories_report;
            } else if (this.q1) {
                TL_ephemeral.TL_reportMessage tL_reportMessage = new TL_ephemeral.TL_reportMessage();
                tL_reportMessage.peer = ce7.s1(this.a).j1(j);
                if (arrayList != null && !arrayList.isEmpty()) {
                    tL_reportMessage.id = ((Integer) arrayList.get(0)).intValue();
                }
                if (str != null) {
                    str2 = str;
                }
                tL_reportMessage.message = str2;
                tL_reportMessage.option = bArr;
                tL_messages_report = tL_reportMessage;
            } else {
                TLRPC.TL_messages_report tL_messages_report2 = new TLRPC.TL_messages_report();
                tL_messages_report2.peer = ce7.s1(this.a).j1(j);
                if (arrayList != null) {
                    tL_messages_report2.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                tL_messages_report2.message = str2;
                tL_messages_report2.option = bArr;
                tL_messages_report = tL_messages_report2;
            }
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_report, new au0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 16));
    }

    @Override
    public final void onBackPressed() {
        vd9 vd9Var;
        kr1 kr1Var = this.l1;
        if ((kr1Var.getCurrentView() instanceof wd9) && (vd9Var = ((wd9) kr1Var.getCurrentView()).n) != null) {
            gl.u1(vd9Var);
        }
        if (kr1Var.getCurrentPosition() > 0) {
            kr1Var.F(kr1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void p0() {
        int i;
        Paint paint = this.m1;
        super.p0();
        try {
            int v0 = pqb.v0(pqb.h5, this.J0);
            if (paint.getColor() != v0) {
                paint.setColor(v0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            if (this.G0 < 0 && (i = this.H0) == this.n1 && v0 != i) {
                this.H0 = v0;
                this.n1 = v0;
                y0(v0);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public xd9(Context context, kqb kqbVar, long j, byte[] bArr) {
        this(true, context, kqbVar, j, false, false, null, bArr);
    }
}
