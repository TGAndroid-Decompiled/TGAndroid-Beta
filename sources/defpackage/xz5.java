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
public final class xz5 extends ky0 {
    public static long A1;
    public static int B1;
    public static ArrayList y1;
    public static long z1;
    public Drawable h1;
    public boolean i1;
    public int j1;
    public ec2 k1;
    public tz5 l1;
    public TextView m1;
    public TextView n1;
    public ArrayList o1;
    public boolean p1;
    public int q1;
    public int r1;
    public TLRPC.Peer s1;
    public TLRPC.Peer t1;
    public TLRPC.InputPeer u1;
    public boolean v1;
    public boolean w1;
    public vz5 x1;

    public static void A0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, vz5 vz5Var) {
        int i2;
        sz5 sz5Var;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            e33 e33Var = new e33(eVar, arrayList, j, vz5Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(e33Var);
                return;
            } else {
                e33Var.show();
                return;
            }
        }
        ?? ky0Var = new ky0(context, false);
        ky0Var.u0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ky0Var.o1 = arrayList2;
        ky0Var.x1 = vz5Var;
        ky0Var.r1 = i;
        Drawable e = z00.e(context, 2131232748);
        ky0Var.h1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) ky0Var.o1.get(i3);
                    if (s87.B1(peer2) == selfId) {
                        ky0Var.t1 = peer2;
                        ky0Var.s1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long B12 = s87.B1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) ky0Var.o1.get(i4);
                    if (s87.B1(peer3) == B12) {
                        ky0Var.t1 = peer3;
                        ky0Var.s1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                ky0Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = ky0Var.h1;
            i2 = wtb.w0(null, wtb.Wg, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int w0 = wtb.w0(null, wtb.h5, false);
            e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            ky0Var.i1 = true;
            ky0Var.j1 = w0;
            ky0Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = w0;
        }
        ky0Var.H(i2);
        if (ky0Var.r1 == 0) {
            ?? rz5Var = new rz5(ky0Var, context);
            rz5Var.setOrientation(1);
            ?? nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(rz5Var);
            ky0Var.N = nestedScrollView;
            sz5Var = rz5Var;
        } else {
            sz5 sz5Var2 = new sz5(ky0Var, context);
            ky0Var.b = sz5Var2;
            sz5Var2.setWillNotDraw(false);
            ViewGroup viewGroup = ky0Var.b;
            int i5 = ky0Var.s0;
            viewGroup.setPadding(i5, 0, i5, 0);
            sz5Var = sz5Var2;
        }
        TLRPC.Chat M0 = yg7.s1(ky0Var.a).M0(Long.valueOf(-j));
        tz5 tz5Var = new tz5(ky0Var, context);
        ky0Var.l1 = tz5Var;
        ky0Var.getContext();
        tz5Var.setLayoutManager(new u86(ky0Var.r1 == 0 ? 0 : 1, false));
        tz5Var.setAdapter(new wz5(ky0Var, context));
        tz5Var.setVerticalScrollBarEnabled(false);
        tz5Var.setClipToPadding(false);
        tz5Var.setEnabled(true);
        tz5Var.setSelectorDrawableColor(0);
        uub.l(tz5Var, 21, wtb.A5, null);
        tz5Var.setOnScrollListener(new uz5(ky0Var));
        tz5Var.setOnItemClickListener(new l0(ky0Var, M0, (byte) 14));
        if (i != 0) {
            sz5Var.addView(tz5Var, sye.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            tz5Var.setSelectorDrawableColor(0);
            tz5Var.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
            ?? imageView = new ImageView(context);
            imageView.setAutoRepeat(true);
            imageView.f(2131624325, 120, 120, null);
            imageView.d();
            sz5Var.addView(imageView, sye.t(160, 160, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        ky0Var.m1 = textView;
        np8.v(textView, 1, 20.0f);
        if (i == 2) {
            uub.X(textView, wtb.eh, null);
        } else {
            uub.X(textView, wtb.j5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (ne2.W(M0)) {
                textView.setText(of6.M0(2131744546, null));
            } else {
                textView.setText(of6.M0(2131744543, null));
            }
            sz5Var.addView(textView, sye.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(of6.M0(2131743024, null));
            } else if (ne2.W(M0)) {
                textView.setText(of6.M0(2131743114, null));
            } else {
                textView.setText(of6.M0(2131743006, null));
            }
            sz5Var.addView(textView, sye.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(ky0Var.getContext());
        ky0Var.n1 = textView2;
        if (i == 2) {
            uub.X(textView2, wtb.fh, null);
        } else {
            uub.X(textView2, wtb.r5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = ky0Var.o1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long B13 = s87.B1((TLRPC.Peer) ky0Var.o1.get(i6));
            if (B13 < 0) {
                TLRPC.Chat M02 = yg7.s1(ky0Var.a).M0(Long.valueOf(-B13));
                if (!ne2.T(M02) || M02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        ky0Var.n1.setMovementMethod(new kl((byte) 0));
        uub.G(ky0Var.n1, wtb.k5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (ne2.T(M0) && !M0.megagroup) {
                sb.append(of6.M0(2131743096, null));
            } else {
                sb.append(of6.M0(2131742971, null));
            }
            if (ky0Var.o1.size() > 1) {
                sb.append("\n\n");
                sb.append(of6.M0(2131743081, null));
            } else {
                ky0Var.l1.setVisibility(8);
            }
            ky0Var.n1.setText(sb);
            ky0Var.n1.setGravity(49);
            sz5Var.addView(ky0Var.n1, sye.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = ky0Var.n1;
            if (z) {
                textView3.setText(of6.M0(2131742969, null));
            } else {
                textView3.setText(of6.M0(2131742970, null));
            }
            ky0Var.n1.setGravity((of6.a0 ? 5 : 3) | 48);
            sz5Var.addView(ky0Var.n1, sye.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            sz5Var.addView(ky0Var.l1, sye.t(ky0Var.o1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        ec2 ec2Var = new ec2(ky0Var, context, false);
        ky0Var.k1 = ec2Var;
        ((View) ec2Var.d).setOnClickListener(new qz5(ky0Var, vz5Var, (byte) 0));
        if (ky0Var.r1 == 0) {
            sz5Var.addView(ec2Var, sye.t(-1, 50, 51, 0, 0, 0, 0));
            ec2 ec2Var2 = new ec2(ky0Var, context, true);
            if (ne2.W(M0)) {
                ec2Var2.a(of6.M0(2131743100, null), false);
            } else {
                ec2Var2.a(of6.M0(2131742979, null), false);
            }
            ((View) ec2Var2.d).setOnClickListener(new me5(ky0Var, (byte) 12));
            sz5Var.addView(ec2Var2, sye.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            sz5Var.addView(ec2Var, sye.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        ky0Var.B0(M0, false);
        if (eVar != 0) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(ky0Var);
                return;
            }
            return;
        }
        ky0Var.show();
    }

    public static void y0(Activity activity, long j, k5 k5Var, fj7 fj7Var) {
        int i = B1;
        int i2 = k5Var.a;
        boolean z = true;
        if (i == i2 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 240000) {
            if (y1.size() != 1) {
                z = false;
            }
            fj7Var.i(z);
            return;
        }
        pd pdVar = new pd(3, null, activity);
        TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
        getgroupcalljoinas.peer = yg7.s1(i2).j1(j);
        pdVar.setOnCancelListener(new pz5(k5Var, ConnectionsManager.getInstance(i2).sendRequest(getgroupcalljoinas, new du0(pdVar, j, k5Var, fj7Var)), (byte) 1));
        try {
            pdVar.q(500L);
        } catch (Exception unused) {
        }
    }

    public static void z0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, vz5 vz5Var) {
        if (context != null) {
            int i2 = B1;
            int i3 = k5Var.a;
            if (i2 == i3 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 300000) {
                if (y1.size() == 1 && i != 0) {
                    vz5Var.a(yg7.s1(i3).j1(s87.B1((TLRPC.Peer) y1.get(0))), false, false, false);
                    return;
                } else {
                    A0(context, j, y1, eVar, i, peer, vz5Var);
                    return;
                }
            }
            pd pdVar = new pd(3, null, context);
            TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
            getgroupcalljoinas.peer = yg7.s1(i3).j1(j);
            pdVar.setOnCancelListener(new pz5(k5Var, ConnectionsManager.getInstance(i3).sendRequest(getgroupcalljoinas, new z45(pdVar, k5Var, vz5Var, j, context, eVar, i, peer)), (byte) 0));
            try {
                pdVar.q(500L);
            } catch (Exception unused) {
            }
        }
    }

    public final void B0(TLRPC.Chat chat, boolean z) {
        String str;
        ec2 ec2Var = this.k1;
        if (this.r1 == 0) {
            if (ne2.W(chat)) {
                ec2Var.a(of6.a0("VoipChannelStartVoiceChat", null, 2131743093, new Object[0]), z);
                return;
            } else {
                ec2Var.a(of6.a0("VoipGroupStartVoiceChat", null, 2131742962, new Object[0]), z);
                return;
            }
        }
        long B12 = s87.B1(this.s1);
        boolean D = uh3.D(B12);
        int i = this.a;
        if (D) {
            ec2Var.a(of6.a0("VoipGroupContinueAs", null, 2131743029, lhc.k(yg7.s1(i).X1(Long.valueOf(B12)), true)), z);
            return;
        }
        TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-B12));
        if (M0 != null) {
            str = M0.title;
        } else {
            str = "";
        }
        ec2Var.a(of6.a0("VoipGroupContinueAs", null, 2131743029, str), z);
    }

    public final void C0() {
        tz5 tz5Var = this.l1;
        if (this.r1 != 0) {
            if (tz5Var.getChildCount() <= 0) {
                int paddingTop = tz5Var.getPaddingTop();
                this.q1 = paddingTop;
                tz5Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = tz5Var.getChildAt(0);
            vb9 vb9Var = (vb9) tz5Var.H(childAt);
            int top = childAt.getTop() - ol.M(9.0f);
            if (top > 0 && vb9Var != null && vb9Var.b() == 0) {
                i = top;
            }
            if (this.q1 != i) {
                this.m1.setTranslationY(ol.M(19.0f) + top);
                this.n1.setTranslationY(ol.M(56.0f) + top);
                this.q1 = i;
                tz5Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override
    public final void E() {
        super.E();
        TLRPC.InputPeer inputPeer = this.u1;
        if (inputPeer != null) {
            vz5 vz5Var = this.x1;
            boolean z = true;
            if (this.o1.size() <= 1) {
                z = false;
            }
            vz5Var.a(inputPeer, z, this.v1, false);
        }
    }

    @Override
    public final void l0() {
        Drawable drawable;
        super.l0();
        try {
            int w0 = wtb.w0(null, wtb.h5, false);
            if (this.i1 && (drawable = this.h1) != null && w0 != this.j1) {
                this.j1 = w0;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}
