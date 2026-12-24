package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_phone_sendGroupCallMessage;
import org.telegram.ui.LaunchActivity;
public abstract class xm6 extends FrameLayout implements f38 {
    public boolean H;
    public u46 I;
    public int J;
    public boolean K;
    public long L;
    public final b73 M;
    public boolean N;
    public float O;
    public float P;
    public long Q;
    public final int R;
    public TLRPC.InputGroupCall S;
    public fn6 T;
    public long U;
    public long V;
    public boolean W;
    public final View a;
    public ArrayList a0;
    public final FrameLayout b;
    public boolean b0;
    public final ew c;
    public final hm6 c0;
    public final di6 d;
    public w51 d0;
    public final zb e;
    public q51 e0;
    public final b9c f;
    public u51 f0;
    public p51 g0;
    public final di6 h;
    public final hm6 h0;
    public ValueAnimator i0;
    public boolean j0;
    public final hm6 k0;
    public final suc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public xm6(Context context, lwb lwbVar, awb awbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.J = -1;
        this.K = true;
        this.M = new b73((byte) 13);
        int i = hwc.w0;
        this.R = i;
        this.a0 = new ArrayList();
        final yl8 yl8Var = (yl8) this;
        this.c0 = new hm6(yl8Var, (byte) 1);
        this.h0 = new hm6(yl8Var, (byte) 2);
        this.j0 = false;
        this.k0 = new hm6(yl8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        ew ewVar = new ew((byte) 25, context, yl8Var);
        this.c = ewVar;
        ewVar.setWillNotDraw(false);
        di6 di6Var = new di6(1, true);
        this.d = di6Var;
        ewVar.setLayoutManager(di6Var);
        zb zbVar = new zb(yl8Var, ewVar, context, i, new dyc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                yl8 yl8Var2 = yl8Var;
                ArrayList arrayList = (ArrayList) obj;
                suc sucVar = (suc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = yl8Var2.r;
                        fn6 fn6Var = yl8Var2.T;
                        if (fn6Var == null) {
                            m = 0;
                        } else {
                            m = fn6Var.m();
                        }
                        yl8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            vm6 vm6Var = (vm6) arrayList2.get(i2);
                            if (vm6Var.b || !vm6Var.e || vm6Var.g >= m) {
                                int i3 = pm6.b;
                                htc M = htc.M(pm6.class);
                                M.H = vm6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = yl8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = tm6.b;
                            htc M2 = htc.M(tm6.class);
                            M2.H = (wm6) arrayList3.get(i2);
                            arrayList.add(M2);
                            i2++;
                        }
                        return;
                }
            }
        }, new cb3(), (byte) 2);
        this.e = zbVar;
        ewVar.setAdapter(zbVar);
        zbVar.r = false;
        ewVar.setPadding(cn.M(8.0f), cn.M(7.5f), cn.M(8.0f), cn.M(7.5f));
        ewVar.setClipToPadding(false);
        addView(ewVar, mgf.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        ewVar.setOnItemClickListener(new kt(yl8Var, awbVar, lwbVar, (byte) 2));
        km6 km6Var = new km6(yl8Var);
        km6Var.m = false;
        km6Var.C = false;
        m93 m93Var = m93.h;
        km6Var.o(m93Var);
        km6Var.n(280L);
        km6Var.D = (byte) 14;
        ewVar.setItemAnimator(km6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232074);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(l8c.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new e95(yl8Var, (byte) 24));
        b9c b9cVar = new b9c(context, null, (byte) 8);
        this.f = b9cVar;
        b9cVar.setWillNotDraw(false);
        di6 di6Var2 = new di6(0, false);
        this.h = di6Var2;
        b9cVar.setLayoutManager(di6Var2);
        suc sucVar = new suc(b9cVar, context, i, 0, false, new dyc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                yl8 yl8Var2 = yl8Var;
                ArrayList arrayList = (ArrayList) obj;
                suc sucVar2 = (suc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = yl8Var2.r;
                        fn6 fn6Var = yl8Var2.T;
                        if (fn6Var == null) {
                            m = 0;
                        } else {
                            m = fn6Var.m();
                        }
                        yl8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            vm6 vm6Var = (vm6) arrayList2.get(i2);
                            if (vm6Var.b || !vm6Var.e || vm6Var.g >= m) {
                                int i3 = pm6.b;
                                htc M = htc.M(pm6.class);
                                M.H = vm6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = yl8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = tm6.b;
                            htc M2 = htc.M(tm6.class);
                            M2.H = (wm6) arrayList3.get(i2);
                            arrayList.add(M2);
                            i2++;
                        }
                        return;
                }
            }
        }, null);
        this.n = sucVar;
        b9cVar.setAdapter(sucVar);
        sucVar.r = false;
        b9cVar.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        b9cVar.setClipToPadding(false);
        addView(b9cVar, mgf.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        b9cVar.setOnItemClickListener(new gm6(yl8Var));
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93Var);
        th3Var.n(350L);
        b9cVar.setItemAnimator(th3Var);
        t(false);
    }

    private long getDefaultPeerId() {
        boolean z;
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        fn6 fn6Var = this.T;
        if (fn6Var != null && fn6Var.o()) {
            TLRPC.GroupCall groupCall = this.T.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (z) {
                return this.Q;
            }
        }
        if (defaultSendAs == null) {
            return hwc.h(this.R).e();
        }
        return km3.n(defaultSendAs);
    }

    private int getListViewTop() {
        ew ewVar = this.c;
        int height = ewVar.getHeight();
        for (int i = 0; i < ewVar.getChildCount(); i++) {
            height = Math.min(ewVar.getChildAt(i).getTop(), height);
        }
        return ewVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return cn.W2(xo6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.V)));
    }

    private String getStarsToastTitle() {
        return xo6.M0(2131744475, null);
    }

    private int getTotalMyStars() {
        int i = (int) this.V;
        for (int i2 = 0; i2 < this.a0.size(); i2++) {
            if (((TL_phone.groupCallDonor) this.a0.get(i2)).my) {
                i = (int) (i + ((TL_phone.groupCallDonor) this.a0.get(i2)).stars);
            }
        }
        return i;
    }

    public final void a() {
        this.V = 0L;
        g(getDefaultPeerId());
        tb8 tb8Var = ((yl8) this).m0.D1;
        sb8 sb8Var = tb8Var.a;
        sb8Var.c(tb8Var);
        sb8Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        vm6 vm6Var;
        ArrayList arrayList2;
        boolean z;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 < arrayList.size()) {
                if (((vm6) arrayList.get(i2)).a == i) {
                    vm6Var = (vm6) arrayList.get(i2);
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                vm6Var = null;
                break;
            }
        }
        if (vm6Var != null) {
            if (vm6Var.a < 0 && vm6Var.e) {
                long j = vm6Var.g;
                if (j > 0) {
                    this.U -= j;
                    i();
                }
            }
            int i3 = 0;
            while (true) {
                arrayList2 = this.s;
                if (i3 >= arrayList2.size()) {
                    break;
                } else if (((wm6) arrayList2.get(i3)).f.contains(vm6Var)) {
                    ((wm6) arrayList2.get(i3)).f.remove(vm6Var);
                    if (((wm6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((wm6) arrayList2.get(i3)).c();
                        l();
                    }
                } else {
                    i3++;
                }
            }
            z = false;
            arrayList.remove(i2);
            this.e.O(true);
            if (z) {
                ConnectionsManager.getInstance(this.R).getCurrentTime();
                Collections.sort(arrayList2, new jm6(this, (byte) 0));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final qm6 c(int i) {
        qm6 qm6Var;
        vm6 vm6Var;
        int i2 = 0;
        while (true) {
            ew ewVar = this.c;
            if (i2 < ewVar.getChildCount()) {
                View childAt = ewVar.getChildAt(i2);
                if ((childAt instanceof qm6) && (vm6Var = (qm6Var = (qm6) childAt).O) != null && vm6Var.a == i) {
                    return qm6Var;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final int d(long j) {
        return ((Integer) Map.EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.I2) {
            int i3 = 0;
            long longValue = ((Long) objArr[0]).longValue();
            TLObject tLObject = (TLObject) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (tLObject instanceof TL_update.TL_updateGroupCallMessage) {
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) tLObject;
                TLRPC.InputGroupCall inputGroupCall = this.S;
                if (inputGroupCall != null && inputGroupCall.id == longValue) {
                    TLRPC.GroupCallMessage groupCallMessage = tL_updateGroupCallMessage.message;
                    int i4 = groupCallMessage.date;
                    int i5 = groupCallMessage.id;
                    boolean z = groupCallMessage.from_admin;
                    long n = km3.n(groupCallMessage.from_id);
                    TLRPC.GroupCallMessage groupCallMessage2 = tL_updateGroupCallMessage.message;
                    k(i4, i5, z, n, groupCallMessage2.message, groupCallMessage2.paid_message_stars, booleanValue);
                }
            } else if (tLObject instanceof TL_update.TL_updateDeleteGroupCallMessages) {
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) tLObject;
                TLRPC.InputGroupCall inputGroupCall2 = this.S;
                if (inputGroupCall2 != null && inputGroupCall2.id == longValue) {
                    ArrayList<Integer> arrayList = tL_updateDeleteGroupCallMessages.messages;
                    int size = arrayList.size();
                    while (i3 < size) {
                        Integer num = arrayList.get(i3);
                        i3++;
                        b(num.intValue());
                    }
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.K) {
            return false;
        }
        if (motionEvent.getAction() == 0 && motionEvent.getY() < r()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ew ewVar = this.c;
        if (view == ewVar) {
            if (ewVar.getAlpha() <= 0.0f) {
                return true;
            }
            float max = Math.max(0.0f, this.O - ewVar.getTop()) + ewVar.getY();
            canvas.saveLayerAlpha(ewVar.getX(), ewVar.getY(), ewVar.getX() + ewVar.getWidth(), ewVar.getY() + ewVar.getHeight(), 255, 31);
            canvas.save();
            canvas.translate(0.0f, Math.min((ewVar.getY() + ewVar.getHeight()) - max, getListViewTop()) * (1.0f - ewVar.getAlpha()));
            canvas.clipRect(0.0f, max, getWidth(), getHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            RectF rectF = cn.P;
            rectF.set(0.0f, max, getWidth(), cn.M(12.0f) + max);
            b73 b73Var = this.M;
            b73Var.l(canvas, rectF, 1, 1.0f);
            rectF.set(0.0f, (ewVar.getY() + ewVar.getHeight()) - cn.M(12.0f), getWidth(), ewVar.getHeight() + ewVar.getBottom());
            b73Var.l(canvas, rectF, 3, 1.0f);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final boolean e() {
        TLRPC.InputGroupCall inputGroupCall;
        TLRPC.GroupCall groupCall;
        if (getDefaultPeerId() >= 0 || getDefaultPeerId() == this.Q) {
            long j = this.Q;
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = this.R;
            if (i >= 0) {
                if (j == hwc.h(i2).e()) {
                    return true;
                }
                return false;
            }
            fn6 fn6Var = this.T;
            if (fn6Var != null && (inputGroupCall = this.S) != null && inputGroupCall.id == fn6Var.j() && (groupCall = this.T.s) != null && groupCall.creator) {
                return true;
            }
            return hh2.w(14, pq7.v1(i2).N0(Long.valueOf(-this.Q)));
        }
        return false;
    }

    public final Integer f(Long l) {
        this.h0.run();
        this.V = l.longValue();
        w51 I = new d61(this.b, new cb3()).I(2131624238, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        long j = 0;
        this.V = 0L;
        this.W = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        fn6 fn6Var = this.T;
        if (fn6Var != null) {
            j = fn6Var.m();
        }
        if (getDefaultPeerId() == this.Q && e()) {
            z = true;
        }
        if (l.longValue() < j && !z) {
            return Integer.MIN_VALUE;
        }
        return Integer.valueOf(n);
    }

    public abstract void g(long j);

    public TLRPC.Peer getDefaultSendAs() {
        return null;
    }

    public int getListViewContentTop() {
        ew ewVar = this.c;
        int height = ewVar.getHeight();
        for (int i = 0; i < ewVar.getChildCount(); i++) {
            height = Math.min(ewVar.getChildAt(i).getTop(), height);
        }
        return height;
    }

    public int getMessagesCount() {
        return this.r.size();
    }

    public long getStarsCount() {
        return this.U + this.V;
    }

    public int getUnreadMessagesCount() {
        long m;
        int i = 0;
        if (this.J < 0) {
            return 0;
        }
        fn6 fn6Var = this.T;
        if (fn6Var == null) {
            m = 0;
        } else {
            m = fn6Var.m();
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                vm6 vm6Var = (vm6) arrayList.get(i);
                int i3 = vm6Var.a;
                if (i3 >= 0 && i3 > this.J && (vm6Var.b || !vm6Var.e || vm6Var.g >= m)) {
                    i2++;
                }
                i++;
            } else {
                return i2;
            }
        }
    }

    public abstract void h(int i, int i2, long j);

    public abstract void i();

    public final void j(boolean z) {
        this.h0.run();
        ArrayList arrayList = new ArrayList();
        if (this.a0 != null) {
            for (int i = 0; i < this.a0.size(); i++) {
                TL_phone.groupCallDonor groupcalldonor = (TL_phone.groupCallDonor) this.a0.get(i);
                TLRPC.TL_messageReactor tL_messageReactor = new TLRPC.TL_messageReactor();
                tL_messageReactor.anonymous = groupcalldonor.anonymous;
                tL_messageReactor.my = groupcalldonor.my;
                tL_messageReactor.count = (int) groupcalldonor.stars;
                tL_messageReactor.peer_id = groupcalldonor.peer_id;
                arrayList.add(tL_messageReactor);
            }
        }
        long e = hwc.h(this.R).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = km3.n(defaultSendAs);
        }
        bb3 bb3Var = new bb3((byte) 1);
        int i2 = this.R;
        ujb ujbVar = new ujb(getContext(), i2, this.Q, null, null, arrayList, !z, true, e, bb3Var);
        yl8 yl8Var = (yl8) this;
        ujbVar.I1 = yl8Var;
        ujbVar.K1 = new gm6(yl8Var);
        ujbVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        wm6 wm6Var;
        boolean z3;
        wm6 wm6Var2;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 < arrayList.size()) {
                if (((vm6) arrayList.get(i4)).a != i2) {
                    i4++;
                } else {
                    return;
                }
            } else {
                int i5 = this.R;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                ?? obj = new Object();
                obj.d = i;
                obj.b = z;
                obj.c = j;
                obj.f = tL_textWithEntities;
                obj.g = j2;
                obj.a = i2;
                obj.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = ps5.b(i5, (int) obj.g, 0);
                long j4 = 0;
                int i6 = (obj.g > 0L ? 1 : (obj.g == 0L ? 0 : -1));
                ArrayList arrayList2 = this.s;
                boolean z4 = true;
                if (i6 > 0 && b > 0 && currentTime - obj.d <= b) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList2.size()) {
                            j3 = j4;
                            if (((wm6) arrayList2.get(i7)).b == j) {
                                wm6Var = (wm6) arrayList2.get(i7);
                                break;
                            } else {
                                i7++;
                                j4 = j3;
                            }
                        } else {
                            j3 = j4;
                            wm6Var = null;
                            break;
                        }
                    }
                    if (wm6Var == null) {
                        ?? obj2 = new Object();
                        ArrayList arrayList3 = new ArrayList();
                        obj2.f = arrayList3;
                        obj2.a = i5;
                        obj2.b = j;
                        arrayList3.add(obj);
                        arrayList2.add(0, obj2);
                        z3 = true;
                        wm6Var2 = obj2;
                    } else {
                        wm6Var.f.add(obj);
                        this.f.n1();
                        z3 = false;
                        wm6Var2 = wm6Var;
                    }
                    wm6Var2.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new jm6(this, (byte) 0));
                    if (!z2) {
                        this.n.O(true);
                    }
                    if (z3) {
                        this.h.m0(0);
                    }
                } else {
                    j3 = 0;
                }
                if (!z2 && obj.e) {
                    long j5 = obj.g;
                    if (j5 > j3) {
                        this.U += j5;
                        i();
                    }
                }
                if (obj.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (obj.a < ((vm6) arrayList.get(size)).a) {
                            i3 = size + 1;
                            break;
                        }
                    }
                }
                i3 = 0;
                arrayList.add(i3, obj);
                if (!z2) {
                    if (arrayList.size() > 2000) {
                        arrayList.subList(2000, arrayList.size()).clear();
                    }
                    this.e.O(true);
                }
                if (i3 <= 0 && !z2 && (!this.c.canScrollVertically(1) || obj.a < 0)) {
                    this.d.g1(0, cn.M(100.0f));
                    int i8 = obj.a;
                    if (i8 > 0) {
                        this.J = i8;
                    }
                }
                invalidate();
                yl8 yl8Var = (yl8) this;
                vr2 vr2Var = yl8Var.m0.B1;
                if (vr2Var != null) {
                    vr2Var.setCount(yl8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && obj.g > j3) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < this.a0.size()) {
                            if (km3.n(((TL_phone.groupCallDonor) this.a0.get(i9)).peer_id) == obj.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.a0.get(i9);
                                break;
                            }
                            i9++;
                        } else {
                            groupcalldonor = null;
                            break;
                        }
                    }
                    if (groupcalldonor == null) {
                        groupcalldonor = new TL_phone.groupCallDonor();
                        if (hwc.h(i5).e() != obj.c) {
                            z4 = false;
                        }
                        groupcalldonor.my = z4;
                        groupcalldonor.peer_id = pq7.v1(i5).B1(obj.c);
                        groupcalldonor.stars = j3;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            if (((wm6) arrayList2.get(i10)).b == obj.c) {
                                ((wm6) arrayList2.get(i10)).b();
                                groupcalldonor.stars += ((wm6) arrayList2.get(i10)).d;
                            }
                        }
                        this.a0.add(groupcalldonor);
                    }
                    long j6 = groupcalldonor.stars;
                    long j7 = obj.g;
                    long j8 = j6 + j7;
                    groupcalldonor.stars = j8;
                    h((int) j8, (int) j7, obj.c);
                }
                s();
                if (z2) {
                    hm6 hm6Var = this.k0;
                    cn.r(hm6Var);
                    cn.h3(hm6Var, 100L);
                }
                fn6 fn6Var = this.T;
                if (fn6Var != null) {
                    fn6Var.O = arrayList;
                    fn6Var.P = arrayList2;
                    return;
                }
                return;
            }
        }
    }

    public final void l() {
        int i;
        int i2;
        u46 u46Var = this.I;
        if (u46Var != null) {
            cn.r(u46Var);
            this.I = null;
        }
        int currentTime = ConnectionsManager.getInstance(this.R).getCurrentTime();
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        int i3 = 0;
        long j = Long.MAX_VALUE;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            wm6 wm6Var = (wm6) obj;
            ArrayList arrayList2 = wm6Var.f;
            int size2 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                vm6 vm6Var = (vm6) obj2;
                long j2 = vm6Var.g;
                if (j2 > 0) {
                    i2 = currentTime;
                    i4 = Math.max(i4, ps5.b(wm6Var.a, (int) j2, 0) + vm6Var.d);
                } else {
                    i2 = currentTime;
                }
                currentTime = i2;
            }
            j = Math.min(j, Math.max(0, i4 - i) * 1000);
            currentTime = currentTime;
        }
        if (j >= Long.MAX_VALUE) {
            return;
        }
        u46 u46Var2 = new u46(this, (byte) 11);
        this.I = u46Var2;
        cn.h3(u46Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.R;
        final int i3 = hwc.h(i2).i();
        final TLMethod_phone_sendGroupCallMessage tLMethod_phone_sendGroupCallMessage = new TLMethod_phone_sendGroupCallMessage();
        tLMethod_phone_sendGroupCallMessage.call = this.S;
        tLMethod_phone_sendGroupCallMessage.message = tL_textWithEntities;
        int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i4 > 0) {
            tLMethod_phone_sendGroupCallMessage.flags |= 1;
            tLMethod_phone_sendGroupCallMessage.allow_paid_stars = j2;
        }
        tLMethod_phone_sendGroupCallMessage.random_id = Utilities.b.nextLong();
        tLMethod_phone_sendGroupCallMessage.flags |= 2;
        tLMethod_phone_sendGroupCallMessage.send_as = pq7.v1(i2).m1(j);
        ConnectionsManager.getInstance(hwc.w0).sendRequest(tLMethod_phone_sendGroupCallMessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                xm6 xm6Var = xm6.this;
                int i5 = i3;
                if (z2) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = pq7.z0(updates, TL_update.TL_updateMessageID.class);
                    int size = z0.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = z0.get(i6);
                        i6++;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        if (tLMethod_phone_sendGroupCallMessage.random_id == tL_updateMessageID.random_id) {
                            int i7 = tL_updateMessageID.id;
                            ArrayList arrayList = xm6Var.r;
                            int size2 = arrayList.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    vm6 vm6Var = (vm6) obj2;
                                    if (vm6Var.a == i5) {
                                        vm6Var.a = i7;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    pq7.v1(xm6Var.R).d4(updates, false);
                } else if (tL_error != null) {
                    cn.g3(new sg2(xm6Var, i5, tL_error, j2, j, tL_textWithEntities));
                }
            }
        });
        if (this.a0 != null && i4 > 0) {
            int i5 = 0;
            while (true) {
                if (i5 < this.a0.size()) {
                    if (((TL_phone.groupCallDonor) this.a0.get(i5)).my) {
                        groupcalldonor = (TL_phone.groupCallDonor) this.a0.get(i5);
                        break;
                    }
                    i5++;
                } else {
                    groupcalldonor = null;
                    break;
                }
            }
            if (groupcalldonor != null) {
                groupcalldonor.stars += j2;
            } else {
                TL_phone.groupCallDonor groupcalldonor2 = new TL_phone.groupCallDonor();
                groupcalldonor2.my = true;
                groupcalldonor2.anonymous = false;
                groupcalldonor2.peer_id = pq7.v1(i2).B1(j);
                groupcalldonor2.stars = j2;
                this.a0.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(hwc.w0).getCurrentTime();
        if (j != this.Q && !e()) {
            i = i3;
            z = false;
        } else {
            i = i3;
            z = true;
        }
        k(currentTime, i, z, j, tL_textWithEntities, j2, false);
        int i6 = i;
        p(false, true);
        return i6;
    }

    public final int n(TLRPC.TL_textWithEntities tL_textWithEntities, long j) {
        return m(getDefaultPeerId(), tL_textWithEntities, j);
    }

    public final void o() {
        int[] iArr;
        w51 w51Var = this.d0;
        hm6 hm6Var = this.h0;
        if (w51Var == null || !w51Var.m) {
            cb3 cb3Var = new cb3();
            q51 q51Var = new q51(getContext(), cb3Var);
            this.e0 = q51Var;
            q51Var.a.f(2131624238, 32, 32, null);
            this.e0.b.setText(getStarsToastTitle());
            u51 u51Var = new u51(cb3Var, getContext(), true, false);
            this.f0 = u51Var;
            u51Var.e(xo6.M0(2131744473, null));
            this.f0.b = new hm6((yl8) this, (byte) 0);
            p51 p51Var = new p51(getContext(), cb3Var);
            this.g0 = p51Var;
            p51Var.b = 5000L;
            p51Var.setColor(l8c.u0(l8c.pj, cb3Var));
            this.f0.addView(this.g0, mgf.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.f0.e.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(30.0f), cn.M(8.0f));
            this.e0.setButton(this.f0);
            w51 f = w51.f(this.b, this.e0, -1);
            this.d0 = f;
            f.s = false;
            f.k(true);
            this.d0.w = hm6Var;
        }
        this.V++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.V, getDefaultPeerId());
        this.e0.b.setText(getStarsToastTitle());
        this.e0.c.setText(getStarsToastSubtitle());
        this.g0.b = 5000L;
        cn.r(hm6Var);
        cn.h3(hm6Var, 5000L);
        long j = this.V;
        tb8 tb8Var = ((yl8) this).m0.D1;
        sb8 sb8Var = tb8Var.a;
        sb8Var.c(tb8Var);
        if (sb8Var.s) {
            sb8Var.s = false;
            sb8Var.a(1.0f, null);
        }
        ArrayList arrayList = sb8Var.e;
        while (arrayList.size() > 4) {
            ((vj9) arrayList.remove(0)).y(true);
        }
        int[] iArr2 = sb8Var.f;
        vj9 vj9Var = new vj9(iArr2[Utilities.c.nextInt(iArr2.length)], cn.M(70.0f), cn.M(70.0f));
        vj9Var.N(sb8Var);
        vj9Var.F(true);
        vj9Var.G(0);
        vj9Var.start();
        arrayList.add(vj9Var);
        sb8Var.invalidate();
        jp jpVar = sb8Var.c;
        jpVar.a();
        jpVar.t("+".concat(xo6.E(j, ',')), true, true);
        qb8 qb8Var = sb8Var.d;
        cn.r(qb8Var);
        cn.h3(qb8Var, 1500L);
        tb8Var.getLocationInWindow(tb8Var.J);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - tb8Var.H;
        int i = (j2 > 100L ? 1 : (j2 == 100L ? 0 : -1));
        float f2 = tb8Var.I;
        if (i < 0) {
            tb8Var.I = f2 + 0.5f;
        } else {
            tb8Var.I = Utilities.i(1.0f - (((float) (j2 - 100)) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.b0((tb8Var.getWidth() / 2.0f) + iArr[0], (tb8Var.getHeight() / 2.0f) + iArr[1], Utilities.i(tb8Var.I, 0.9f, 0.3f));
            tb8Var.I = 0.0f;
            tb8Var.H = currentTimeMillis;
        }
        i();
    }

    @Override
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.S != null) {
            hm6 hm6Var = this.c0;
            cn.r(hm6Var);
            cn.g3(hm6Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.S != null) {
            cn.r(this.c0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < r()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < r()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public abstract void p(boolean z, boolean z2);

    public final boolean q(long j, TLRPC.InputGroupCall inputGroupCall) {
        long j2;
        boolean z;
        TLRPC.InputGroupCall inputGroupCall2 = this.S;
        long j3 = 0;
        if (inputGroupCall2 == null) {
            j2 = 0;
        } else {
            j2 = inputGroupCall2.id;
        }
        if (inputGroupCall != null) {
            j3 = inputGroupCall.id;
        }
        if (j2 != j3) {
            this.r.clear();
            z = true;
            this.e.O(true);
        } else {
            z = false;
        }
        TLRPC.InputGroupCall inputGroupCall3 = this.S;
        int i = j38.I2;
        int i2 = this.R;
        if (inputGroupCall3 != null) {
            j38.f(i2).n(this, i);
        }
        this.Q = j;
        this.S = inputGroupCall;
        if (inputGroupCall != null) {
            j38.f(i2).b(this, i);
        }
        if (z) {
            this.h0.run();
            hm6 hm6Var = this.c0;
            if (inputGroupCall == null) {
                cn.r(hm6Var);
                return z;
            }
            hm6Var.run();
        }
        return z;
    }

    public final float r() {
        ew ewVar = this.c;
        return Math.max(Math.max(0.0f, this.O - ewVar.getTop()), getListViewContentTop()) + ewVar.getY();
    }

    public final void s() {
        um6 um6Var;
        wm6 wm6Var;
        qm6 qm6Var;
        vm6 vm6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a0;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new d53((byte) 29));
        int size = arrayList.size();
        int i = 0;
        int i2 = Integer.MIN_VALUE;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            TL_phone.groupCallDonor groupcalldonor = (TL_phone.groupCallDonor) obj;
            int i5 = (int) groupcalldonor.stars;
            if (i5 != i2) {
                i3++;
                i2 = i5;
            }
            if (i3 > 3) {
                break;
            }
            hashMap.put(Long.valueOf(km3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
        }
        int i6 = 0;
        while (true) {
            ew ewVar = this.c;
            if (i6 >= ewVar.getChildCount()) {
                break;
            }
            View childAt = ewVar.getChildAt(i6);
            if ((childAt instanceof qm6) && (vm6Var = (qm6Var = (qm6) childAt).O) != null) {
                int d = d(vm6Var.c);
                vm6 vm6Var2 = qm6Var.O;
                if (d != vm6Var2.h) {
                    vm6Var2.h = d;
                    qm6Var.set(vm6Var2);
                }
            }
            i6++;
        }
        int i7 = 0;
        while (true) {
            ArrayList arrayList3 = this.r;
            if (i7 >= arrayList3.size()) {
                break;
            }
            vm6 vm6Var3 = (vm6) arrayList3.get(i7);
            int d2 = d(vm6Var3.c);
            if (d2 != vm6Var3.h) {
                vm6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            b9c b9cVar = this.f;
            if (i8 >= b9cVar.getChildCount()) {
                break;
            }
            View childAt2 = b9cVar.getChildAt(i8);
            if ((childAt2 instanceof um6) && (wm6Var = (um6Var = (um6) childAt2).f) != null) {
                int d3 = d(wm6Var.b);
                wm6 wm6Var2 = um6Var.f;
                if (d3 != wm6Var2.e) {
                    wm6Var2.e = d3;
                    um6Var.set(wm6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i < arrayList4.size()) {
                wm6 wm6Var3 = (wm6) arrayList4.get(i);
                int d4 = d(wm6Var3.b);
                if (d4 != wm6Var3.e) {
                    wm6Var3.e = d4;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setAllowTouches(boolean z) {
        this.K = z;
    }

    public void setLivePlayer(fn6 fn6Var) {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        if (this.T == null) {
            z = true;
        } else {
            z = false;
        }
        this.T = fn6Var;
        if (z && fn6Var != null && (arrayList = fn6Var.O) != null && (arrayList2 = fn6Var.P) != null && arrayList != (arrayList3 = this.r) && arrayList2 != (arrayList4 = this.s) && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            arrayList3.addAll(fn6Var.O);
            arrayList4.addAll(fn6Var.P);
            this.e.O(true);
            ConnectionsManager.getInstance(this.R).getCurrentTime();
            Collections.sort(arrayList4, new jm6(this, (byte) 0));
            this.n.O(true);
            t(false);
        }
    }

    public final void t(boolean z) {
        float M;
        float M2;
        float M3;
        float M4;
        ArrayList arrayList = this.s;
        if (z && this.N == (!arrayList.isEmpty())) {
            return;
        }
        boolean isEmpty = arrayList.isEmpty();
        this.N = !isEmpty;
        float f = 1.0f;
        b9c b9cVar = this.f;
        ew ewVar = this.c;
        if (z) {
            ViewPropertyAnimator animate = ewVar.animate();
            if (this.N) {
                M3 = 0.0f;
            } else {
                M3 = cn.M(35.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M3);
            m93 m93Var = m93.h;
            translationY.setInterpolator(m93Var).setUpdateListener(new bm6(this, (byte) 2)).setDuration(420L).start();
            ViewPropertyAnimator animate2 = b9cVar.animate();
            if (this.N) {
                M4 = 0.0f;
            } else {
                M4 = cn.M(35.0f);
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(M4);
            if (!this.N) {
                f = 0.0f;
            }
            translationY2.alpha(f).setInterpolator(m93Var).setDuration(420L).start();
            return;
        }
        if (!isEmpty) {
            M = 0.0f;
        } else {
            M = cn.M(35.0f);
        }
        ewVar.setTranslationY(M);
        if (this.N) {
            M2 = 0.0f;
        } else {
            M2 = cn.M(35.0f);
        }
        b9cVar.setTranslationY(M2);
        if (!this.N) {
            f = 0.0f;
        }
        b9cVar.setAlpha(f);
        invalidate();
    }
}
