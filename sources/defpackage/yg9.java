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
public final class yg9 extends ly0 {
    public static final int r1 = 0;
    public final js1 h1;
    public final Paint i1;
    public int j1;
    public final boolean k1;
    public final boolean l1;
    public final boolean m1;
    public final ArrayList n1;
    public final byte[] o1;
    public final long p1;
    public ug9 q1;

    public yg9(boolean z, Context context, stb stbVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, stbVar, context, true);
        Paint paint = new Paint(1);
        this.i1 = paint;
        this.k1 = z;
        this.n1 = arrayList;
        this.l1 = z2;
        this.m1 = z3;
        this.o1 = bArr;
        this.p1 = j;
        int i = wtb.h5;
        paint.setColor(wtb.v0(i, stbVar));
        I(i);
        this.j1 = this.F0;
        this.O0 = true;
        this.P0 = true;
        this.b = new tg9(this, context);
        js1 js1Var = new js1((byte) 7, context, this);
        this.h1 = js1Var;
        int i2 = this.s0;
        js1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(js1Var, sye.e(-1, -1, 119));
        js1Var.setAdapter(new zn0((byte) 5, context, this));
        if (arrayList == null && bArr == null) {
            if (z) {
                D0(null);
            } else {
                E0(null);
            }
        }
    }

    public static void A0(long j, e eVar) {
        int currentAccount = eVar.getCurrentAccount();
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        y0(currentAccount, context, j, false, false, new ArrayList(), null, null, new byte[0], null, null);
    }

    public static void B0(cw1 cw1Var, u87 u87Var) {
        int f1;
        int currentAccount = cw1Var.getCurrentAccount();
        Activity parentActivity = cw1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        if (u87.d3(u87Var.k)) {
            f1 = u87Var.Q0();
        } else {
            f1 = u87Var.f1();
        }
        y0(currentAccount, parentActivity, u87.B0(u87Var.k), false, u87.d3(u87Var.k), new ArrayList(Collections.singleton(Integer.valueOf(f1))), c41.b0(cw1Var), cw1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void C0(cw1 cw1Var, u87 u87Var, stb stbVar) {
        if (cw1Var != null) {
            int currentAccount = cw1Var.getCurrentAccount();
            Activity parentActivity = cw1Var.getParentActivity();
            long a = cw1Var.a();
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = u87Var.R0;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new ws0(parentActivity, stbVar, a, bArr, cw1Var, u87Var, currentAccount));
        }
    }

    public static void y0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final c41 c41Var, final stb stbVar, byte[] bArr, String str, final qic qicVar) {
        TLRPC.TL_messages_report tL_messages_report;
        if (context != null) {
            final boolean[] zArr = {false};
            String str2 = "";
            if (z) {
                TL_stories.TL_stories_report tL_stories_report = new TL_stories.TL_stories_report();
                tL_stories_report.peer = ah7.s1(i).j1(j);
                tL_stories_report.id.addAll(arrayList);
                tL_stories_report.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tL_stories_report.message = str2;
                tL_messages_report = tL_stories_report;
            } else if (z2) {
                TL_ephemeral.TL_reportMessage tL_reportMessage = new TL_ephemeral.TL_reportMessage();
                tL_reportMessage.peer = ah7.s1(i).j1(j);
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
                tL_messages_report2.peer = ah7.s1(i).j1(j);
                tL_messages_report2.id.addAll(arrayList);
                tL_messages_report2.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tL_messages_report2.message = str2;
                tL_messages_report = tL_messages_report2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_report, new qc((byte) 0), new jic() {
                @Override
                public final void a(Object obj, Object obj2) {
                    TLRPC.ReportResult reportResult = (TLRPC.ReportResult) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    boolean z3 = reportResult instanceof TLRPC.TL_reportResultChooseOption;
                    boolean[] zArr2 = zArr;
                    qic qicVar2 = qicVar;
                    if (!z3 && !(reportResult instanceof TLRPC.TL_reportResultAddComment)) {
                        pl.f3(new ng9((byte) 1, qicVar2, zArr2), 200L);
                        return;
                    }
                    yg9 yg9Var = new yg9(false, context, stbVar, j, z, z2, arrayList, null);
                    if (z3) {
                        yg9Var.E0((TLRPC.TL_reportResultChooseOption) reportResult);
                    } else if (reportResult instanceof TLRPC.TL_reportResultAddComment) {
                        TLRPC.TL_reportResultAddComment tL_reportResultAddComment = (TLRPC.TL_reportResultAddComment) reportResult;
                        View[] viewPages = yg9Var.h1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof xg9) {
                            ((xg9) view).a(0);
                            yg9Var.b.post(new s49(viewPages, tL_reportResultAddComment, (byte) 17));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof xg9) {
                            ((xg9) view2).a(1);
                        }
                    }
                    yg9Var.q1 = new oo3(zArr2, qicVar2, c41Var, (byte) 27);
                    yg9Var.n(new ng9((byte) 0, qicVar2, zArr2));
                    yg9Var.show();
                }
            });
        }
    }

    public static void z0(int i, Context context, c41 c41Var, long j) {
        y0(i, context, j, false, false, new ArrayList(), c41Var, null, new byte[0], null, null);
    }

    public final void D0(TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption) {
        View[] viewPages = this.h1.getViewPages();
        View view = viewPages[0];
        if (view instanceof xg9) {
            ((xg9) view).a(0);
            this.b.post(new s49(viewPages, tL_channels_sponsoredMessageReportResultChooseOption, (byte) 16));
        }
        View view2 = viewPages[1];
        if (view2 instanceof xg9) {
            ((xg9) view2).a(1);
        }
    }

    public final void E0(TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption) {
        View[] viewPages = this.h1.getViewPages();
        View view = viewPages[0];
        if (view instanceof xg9) {
            ((xg9) view).a(0);
            this.b.post(new s49(viewPages, tL_reportResultChooseOption, (byte) 15));
        }
        View view2 = viewPages[1];
        if (view2 instanceof xg9) {
            ((xg9) view2).a(1);
        }
    }

    public final void F0(CharSequence charSequence, byte[] bArr, String str) {
        TLRPC.TL_messages_report tL_messages_report;
        if (this.k1) {
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            tL_messages_reportSponsoredMessage.random_id = this.o1;
            tL_messages_reportSponsoredMessage.option = bArr;
            tL_messages_report = tL_messages_reportSponsoredMessage;
        } else {
            boolean z = this.l1;
            String str2 = "";
            long j = this.p1;
            ArrayList arrayList = this.n1;
            if (z) {
                TL_stories.TL_stories_report tL_stories_report = new TL_stories.TL_stories_report();
                tL_stories_report.peer = ah7.s1(this.a).j1(j);
                if (arrayList != null) {
                    tL_stories_report.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                tL_stories_report.message = str2;
                tL_stories_report.option = bArr;
                tL_messages_report = tL_stories_report;
            } else if (this.m1) {
                TL_ephemeral.TL_reportMessage tL_reportMessage = new TL_ephemeral.TL_reportMessage();
                tL_reportMessage.peer = ah7.s1(this.a).j1(j);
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
                tL_messages_report2.peer = ah7.s1(this.a).j1(j);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_report, new zu0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 16));
    }

    @Override
    public final void l0() {
        int i;
        Paint paint = this.i1;
        super.l0();
        try {
            int v0 = wtb.v0(wtb.h5, this.H0);
            if (paint.getColor() != v0) {
                paint.setColor(v0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            if (this.E0 < 0 && (i = this.F0) == this.j1 && v0 != i) {
                this.F0 = v0;
                this.j1 = v0;
                t0(v0);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        wg9 wg9Var;
        js1 js1Var = this.h1;
        if ((js1Var.getCurrentView() instanceof xg9) && (wg9Var = ((xg9) js1Var.getCurrentView()).n) != null) {
            pl.v1(wg9Var);
        }
        if (js1Var.getCurrentPosition() > 0) {
            js1Var.D(js1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final boolean z() {
        View currentView = this.h1.getCurrentView();
        if (!(currentView instanceof xg9)) {
            return true;
        }
        return !((xg9) currentView).f.canScrollVertically(-1);
    }

    public yg9(Context context, stb stbVar, long j, byte[] bArr) {
        this(true, context, stbVar, j, false, false, null, bArr);
    }
}
