package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class xx5 extends my0 {
    public static ArrayList C1;
    public static long D1;
    public static long E1;
    public static int F1;
    public boolean A1;
    public vx5 B1;
    public Drawable l1;
    public boolean m1;
    public int n1;
    public tb2 o1;
    public tx5 p1;
    public TextView q1;
    public TextView r1;
    public ArrayList s1;
    public boolean t1;
    public int u1;
    public int v1;
    public TLRPC.Peer w1;
    public TLRPC.Peer x1;
    public TLRPC.InputPeer y1;
    public boolean z1;

    public static void E0(Activity activity, long j, k5 k5Var, fh7 fh7Var) {
        int i = F1;
        int i2 = k5Var.a;
        boolean z = true;
        if (i == i2 && E1 == j && C1 != null && SystemClock.elapsedRealtime() - D1 < 240000) {
            if (C1.size() != 1) {
                z = false;
            }
            fh7Var.A(z);
            return;
        }
        ie ieVar = new ie(3, null, activity);
        TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
        getgroupcalljoinas.peer = ye7.t1(i2).k1(j);
        ieVar.setOnCancelListener(new px5(k5Var, ConnectionsManager.getInstance(i2).sendRequest(getgroupcalljoinas, new fu0(ieVar, j, k5Var, fh7Var)), (byte) 1));
        try {
            ieVar.q(500L);
        } catch (Exception unused) {
        }
    }

    public static void F0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, vx5 vx5Var) {
        if (context != null) {
            int i2 = F1;
            int i3 = k5Var.a;
            if (i2 == i3 && E1 == j && C1 != null && SystemClock.elapsedRealtime() - D1 < 300000) {
                if (C1.size() == 1 && i != 0) {
                    vx5Var.a(ye7.t1(i3).k1(s67.B1((TLRPC.Peer) C1.get(0))), false, false, false);
                    return;
                } else {
                    G0(context, j, C1, eVar, i, peer, vx5Var);
                    return;
                }
            }
            ie ieVar = new ie(3, null, context);
            TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
            getgroupcalljoinas.peer = ye7.t1(i3).k1(j);
            ieVar.setOnCancelListener(new px5(k5Var, ConnectionsManager.getInstance(i3).sendRequest(getgroupcalljoinas, new i35(ieVar, k5Var, vx5Var, j, context, eVar, i, peer)), (byte) 0));
            try {
                ieVar.q(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static void G0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, vx5 vx5Var) {
        int i2;
        sx5 sx5Var;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            n23 n23Var = new n23(eVar, arrayList, j, vx5Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(n23Var);
                return;
            } else {
                n23Var.show();
                return;
            }
        }
        ?? my0Var = new my0(context, false);
        my0Var.w0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        my0Var.s1 = arrayList2;
        my0Var.B1 = vx5Var;
        my0Var.v1 = i;
        Drawable e = b10.e(context, 2131232745);
        my0Var.l1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) my0Var.s1.get(i3);
                    if (s67.B1(peer2) == selfId) {
                        my0Var.x1 = peer2;
                        my0Var.w1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long B1 = s67.B1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) my0Var.s1.get(i4);
                    if (s67.B1(peer3) == B1) {
                        my0Var.x1 = peer3;
                        my0Var.w1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                my0Var.w1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = my0Var.l1;
            i2 = brb.w0(null, brb.Wg, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int w0 = brb.w0(null, brb.h5, false);
            e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            my0Var.m1 = true;
            my0Var.n1 = w0;
            my0Var.w1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = w0;
        }
        my0Var.K(i2);
        if (my0Var.v1 == 0) {
            ?? rx5Var = new rx5(my0Var, context);
            rx5Var.setOrientation(1);
            ?? nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(rx5Var);
            my0Var.O = nestedScrollView;
            sx5Var = rx5Var;
        } else {
            sx5 sx5Var2 = new sx5(my0Var, context);
            my0Var.b = sx5Var2;
            sx5Var2.setWillNotDraw(false);
            ViewGroup viewGroup = my0Var.b;
            int i5 = my0Var.u0;
            viewGroup.setPadding(i5, 0, i5, 0);
            sx5Var = sx5Var2;
        }
        TLRPC.Chat N0 = ye7.t1(my0Var.a).N0(Long.valueOf(-j));
        tx5 tx5Var = new tx5(my0Var, context);
        my0Var.p1 = tx5Var;
        my0Var.getContext();
        tx5Var.setLayoutManager(new v66(my0Var.v1 == 0 ? 0 : 1, false));
        tx5Var.setAdapter(new wx5(my0Var, context));
        tx5Var.setVerticalScrollBarEnabled(false);
        tx5Var.setClipToPadding(false);
        tx5Var.setEnabled(true);
        tx5Var.setSelectorDrawableColor(0);
        asb.l(tx5Var, 21, brb.A5, null);
        tx5Var.setOnScrollListener(new ux5(my0Var));
        tx5Var.setOnItemClickListener(new l0(my0Var, N0, (byte) 14));
        if (i != 0) {
            sx5Var.addView(tx5Var, dve.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            tx5Var.setSelectorDrawableColor(0);
            tx5Var.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
            ?? imageView = new ImageView(context);
            imageView.setAutoRepeat(true);
            imageView.f(2131624323, 120, 120, null);
            imageView.d();
            sx5Var.addView(imageView, dve.t(160, 160, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        my0Var.q1 = textView;
        um8.v(textView, 1, 20.0f);
        if (i == 2) {
            asb.X(textView, brb.eh, null);
        } else {
            asb.X(textView, brb.j5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (de2.W(N0)) {
                textView.setText(nd6.M0(2131744528, null));
            } else {
                textView.setText(nd6.M0(2131744525, null));
            }
            sx5Var.addView(textView, dve.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(nd6.M0(2131743006, null));
            } else if (de2.W(N0)) {
                textView.setText(nd6.M0(2131743096, null));
            } else {
                textView.setText(nd6.M0(2131742988, null));
            }
            sx5Var.addView(textView, dve.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(my0Var.getContext());
        my0Var.r1 = textView2;
        if (i == 2) {
            asb.X(textView2, brb.fh, null);
        } else {
            asb.X(textView2, brb.r5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = my0Var.s1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long B12 = s67.B1((TLRPC.Peer) my0Var.s1.get(i6));
            if (B12 < 0) {
                TLRPC.Chat N02 = ye7.t1(my0Var.a).N0(Long.valueOf(-B12));
                if (!de2.T(N02) || N02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        my0Var.r1.setMovementMethod(new dm((byte) 0));
        asb.G(my0Var.r1, brb.k5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (de2.T(N0) && !N0.megagroup) {
                sb.append(nd6.M0(2131743078, null));
            } else {
                sb.append(nd6.M0(2131742953, null));
            }
            if (my0Var.s1.size() > 1) {
                sb.append("\n\n");
                sb.append(nd6.M0(2131743063, null));
            } else {
                my0Var.p1.setVisibility(8);
            }
            my0Var.r1.setText(sb);
            my0Var.r1.setGravity(49);
            sx5Var.addView(my0Var.r1, dve.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = my0Var.r1;
            if (z) {
                textView3.setText(nd6.M0(2131742951, null));
            } else {
                textView3.setText(nd6.M0(2131742952, null));
            }
            my0Var.r1.setGravity((nd6.a0 ? 5 : 3) | 48);
            sx5Var.addView(my0Var.r1, dve.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            sx5Var.addView(my0Var.p1, dve.t(my0Var.s1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        tb2 tb2Var = new tb2(my0Var, context, false);
        my0Var.o1 = tb2Var;
        ((View) tb2Var.d).setOnClickListener(new qx5(my0Var, vx5Var, (byte) 0));
        if (my0Var.v1 == 0) {
            sx5Var.addView(tb2Var, dve.t(-1, 50, 51, 0, 0, 0, 0));
            tb2 tb2Var2 = new tb2(my0Var, context, true);
            if (de2.W(N0)) {
                tb2Var2.a(nd6.M0(2131743082, null), false);
            } else {
                tb2Var2.a(nd6.M0(2131742961, null), false);
            }
            ((View) tb2Var2.d).setOnClickListener(new fc5(my0Var, (byte) 13));
            sx5Var.addView(tb2Var2, dve.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            sx5Var.addView(tb2Var, dve.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        my0Var.H0(N0, false);
        if (eVar != 0) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(my0Var);
                return;
            }
            return;
        }
        my0Var.show();
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void H() {
        super.H();
        TLRPC.InputPeer inputPeer = this.y1;
        if (inputPeer != null) {
            vx5 vx5Var = this.B1;
            boolean z = true;
            if (this.s1.size() <= 1) {
                z = false;
            }
            vx5Var.a(inputPeer, z, this.z1, false);
        }
    }

    public final void H0(TLRPC.Chat chat, boolean z) {
        String str;
        tb2 tb2Var = this.o1;
        if (this.v1 == 0) {
            if (de2.W(chat)) {
                tb2Var.a(nd6.a0("VoipChannelStartVoiceChat", null, 2131743075, new Object[0]), z);
                return;
            } else {
                tb2Var.a(nd6.a0("VoipGroupStartVoiceChat", null, 2131742944, new Object[0]), z);
                return;
            }
        }
        long B1 = s67.B1(this.w1);
        boolean D = fh3.D(B1);
        int i = this.a;
        if (D) {
            tb2Var.a(nd6.a0("VoipGroupContinueAs", null, 2131743011, nec.k(ye7.t1(i).Y1(Long.valueOf(B1)), true)), z);
            return;
        }
        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-B1));
        if (N0 != null) {
            str = N0.title;
        } else {
            str = "";
        }
        tb2Var.a(nd6.a0("VoipGroupContinueAs", null, 2131743011, str), z);
    }

    public final void I0() {
        tx5 tx5Var = this.p1;
        if (this.v1 != 0) {
            if (tx5Var.getChildCount() <= 0) {
                int paddingTop = tx5Var.getPaddingTop();
                this.u1 = paddingTop;
                tx5Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = tx5Var.getChildAt(0);
            e99 e99Var = (e99) tx5Var.H(childAt);
            int top = childAt.getTop() - hm.L(9.0f);
            if (top > 0 && e99Var != null && e99Var.b() == 0) {
                i = top;
            }
            if (this.u1 != i) {
                this.q1.setTranslationY(hm.L(19.0f) + top);
                this.r1.setTranslationY(hm.L(56.0f) + top);
                this.u1 = i;
                tx5Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override
    public final void q0() {
        Drawable drawable;
        super.q0();
        try {
            int w0 = brb.w0(null, brb.h5, false);
            if (this.m1 && (drawable = this.l1) != null && w0 != this.n1) {
                this.n1 = w0;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
