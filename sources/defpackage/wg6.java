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
public abstract class wg6 extends FrameLayout implements tw7 {
    public boolean E;
    public v86 F;
    public int G;
    public boolean H;
    public long I;
    public final ue3 J;
    public boolean K;
    public float L;
    public float M;
    public long N;
    public final int O;
    public TLRPC.InputGroupCall P;
    public eh6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final fg6 W;
    public final View a;
    public b41 a0;
    public final FrameLayout b;
    public v31 b0;
    public final cv c;
    public z31 c0;
    public final cc6 d;
    public u31 d0;
    public final zb e;
    public final fg6 e0;
    public final f1c f;
    public ValueAnimator f0;
    public boolean g0;
    public final cc6 h;
    public final fg6 h0;
    public final jmc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public wg6(Context context, qob qobVar, fob fobVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        this.H = true;
        this.J = new ue3((byte) 9);
        int i = znc.t0;
        this.O = i;
        this.U = new ArrayList();
        final kf8 kf8Var = (kf8) this;
        this.W = new fg6(kf8Var, (byte) 1);
        this.e0 = new fg6(kf8Var, (byte) 2);
        this.g0 = false;
        this.h0 = new fg6(kf8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        cv cvVar = new cv((byte) 25, context, kf8Var);
        this.c = cvVar;
        cvVar.setWillNotDraw(false);
        cc6 cc6Var = new cc6(1, true);
        this.d = cc6Var;
        cvVar.setLayoutManager(cc6Var);
        zb zbVar = new zb(kf8Var, cvVar, context, i, new vpc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                kf8 kf8Var2 = kf8Var;
                ArrayList arrayList = (ArrayList) obj;
                jmc jmcVar = (jmc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = kf8Var2.r;
                        eh6 eh6Var = kf8Var2.Q;
                        if (eh6Var == null) {
                            m = 0;
                        } else {
                            m = eh6Var.m();
                        }
                        kf8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            ug6 ug6Var = (ug6) arrayList2.get(i2);
                            if (ug6Var.b || !ug6Var.e || ug6Var.g >= m) {
                                int i3 = og6.b;
                                ykc M = ykc.M(og6.class);
                                M.H = ug6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = kf8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = sg6.b;
                            ykc M2 = ykc.M(sg6.class);
                            M2.H = (vg6) arrayList3.get(i2);
                            arrayList.add(M2);
                            i2++;
                        }
                        return;
                }
            }
        }, new n83(), (byte) 2);
        this.e = zbVar;
        cvVar.setAdapter(zbVar);
        zbVar.r = false;
        cvVar.setPadding(bm.M(8.0f), bm.M(7.5f), bm.M(8.0f), bm.M(7.5f));
        cvVar.setClipToPadding(false);
        addView(cvVar, o6f.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        cvVar.setOnItemClickListener(new is(kf8Var, fobVar, qobVar, (byte) 2));
        jg6 jg6Var = new jg6(kf8Var);
        jg6Var.m = false;
        jg6Var.C = false;
        a73 a73Var = a73.h;
        jg6Var.o(a73Var);
        jg6Var.n(280L);
        jg6Var.D = (byte) 14;
        cvVar.setItemAnimator(jg6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232073);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(p0c.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new uf5(kf8Var, (byte) 23));
        f1c f1cVar = new f1c(context, null, (byte) 8);
        this.f = f1cVar;
        f1cVar.setWillNotDraw(false);
        cc6 cc6Var2 = new cc6(0, false);
        this.h = cc6Var2;
        f1cVar.setLayoutManager(cc6Var2);
        jmc jmcVar = new jmc(f1cVar, context, i, 0, false, new vpc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                kf8 kf8Var2 = kf8Var;
                ArrayList arrayList = (ArrayList) obj;
                jmc jmcVar2 = (jmc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = kf8Var2.r;
                        eh6 eh6Var = kf8Var2.Q;
                        if (eh6Var == null) {
                            m = 0;
                        } else {
                            m = eh6Var.m();
                        }
                        kf8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            ug6 ug6Var = (ug6) arrayList2.get(i2);
                            if (ug6Var.b || !ug6Var.e || ug6Var.g >= m) {
                                int i3 = og6.b;
                                ykc M = ykc.M(og6.class);
                                M.H = ug6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = kf8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = sg6.b;
                            ykc M2 = ykc.M(sg6.class);
                            M2.H = (vg6) arrayList3.get(i2);
                            arrayList.add(M2);
                            i2++;
                        }
                        return;
                }
            }
        }, null);
        this.n = jmcVar;
        f1cVar.setAdapter(jmcVar);
        jmcVar.r = false;
        f1cVar.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        f1cVar.setClipToPadding(false);
        addView(f1cVar, o6f.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        f1cVar.setOnItemClickListener(new eg6(kf8Var));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73Var);
        qe3Var.n(350L);
        f1cVar.setItemAnimator(qe3Var);
        t(false);
    }

    private long getDefaultPeerId() {
        boolean z;
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        eh6 eh6Var = this.Q;
        if (eh6Var != null && eh6Var.o()) {
            TLRPC.GroupCall groupCall = this.Q.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (z) {
                return this.N;
            }
        }
        if (defaultSendAs == null) {
            return znc.h(this.O).e();
        }
        return qi3.n(defaultSendAs);
    }

    private int getListViewTop() {
        cv cvVar = this.c;
        int height = cvVar.getHeight();
        for (int i = 0; i < cvVar.getChildCount(); i++) {
            height = Math.min(cvVar.getChildAt(i).getTop(), height);
        }
        return cvVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return bm.W2(wi6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return wi6.M0(2131744506, null);
    }

    private int getTotalMyStars() {
        int i = (int) this.S;
        for (int i2 = 0; i2 < this.U.size(); i2++) {
            if (((TL_phone.groupCallDonor) this.U.get(i2)).my) {
                i = (int) (i + ((TL_phone.groupCallDonor) this.U.get(i2)).stars);
            }
        }
        return i;
    }

    public final void a() {
        this.S = 0L;
        g(getDefaultPeerId());
        g58 g58Var = ((kf8) this).j0.A1;
        f58 f58Var = g58Var.a;
        f58Var.c(g58Var);
        f58Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        ug6 ug6Var;
        ArrayList arrayList2;
        boolean z;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 < arrayList.size()) {
                if (((ug6) arrayList.get(i2)).a == i) {
                    ug6Var = (ug6) arrayList.get(i2);
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                ug6Var = null;
                break;
            }
        }
        if (ug6Var != null) {
            if (ug6Var.a < 0 && ug6Var.e) {
                long j = ug6Var.g;
                if (j > 0) {
                    this.R -= j;
                    i();
                }
            }
            int i3 = 0;
            while (true) {
                arrayList2 = this.s;
                if (i3 >= arrayList2.size()) {
                    break;
                } else if (((vg6) arrayList2.get(i3)).f.contains(ug6Var)) {
                    ((vg6) arrayList2.get(i3)).f.remove(ug6Var);
                    if (((vg6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((vg6) arrayList2.get(i3)).c();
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
                ConnectionsManager.getInstance(this.O).getCurrentTime();
                Collections.sort(arrayList2, new ig6(this, (byte) 0));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final pg6 c(int i) {
        pg6 pg6Var;
        ug6 ug6Var;
        int i2 = 0;
        while (true) {
            cv cvVar = this.c;
            if (i2 < cvVar.getChildCount()) {
                View childAt = cvVar.getChildAt(i2);
                if ((childAt instanceof pg6) && (ug6Var = (pg6Var = (pg6) childAt).L) != null && ug6Var.a == i) {
                    return pg6Var;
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
        if (i == xw7.I2) {
            int i3 = 0;
            long longValue = ((Long) objArr[0]).longValue();
            TLObject tLObject = (TLObject) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (tLObject instanceof TL_update.TL_updateGroupCallMessage) {
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) tLObject;
                TLRPC.InputGroupCall inputGroupCall = this.P;
                if (inputGroupCall != null && inputGroupCall.id == longValue) {
                    TLRPC.GroupCallMessage groupCallMessage = tL_updateGroupCallMessage.message;
                    int i4 = groupCallMessage.date;
                    int i5 = groupCallMessage.id;
                    boolean z = groupCallMessage.from_admin;
                    long n = qi3.n(groupCallMessage.from_id);
                    TLRPC.GroupCallMessage groupCallMessage2 = tL_updateGroupCallMessage.message;
                    k(i4, i5, z, n, groupCallMessage2.message, groupCallMessage2.paid_message_stars, booleanValue);
                }
            } else if (tLObject instanceof TL_update.TL_updateDeleteGroupCallMessages) {
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) tLObject;
                TLRPC.InputGroupCall inputGroupCall2 = this.P;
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
        if (!this.H) {
            return false;
        }
        if (motionEvent.getAction() == 0 && motionEvent.getY() < r()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        cv cvVar = this.c;
        if (view == cvVar) {
            if (cvVar.getAlpha() <= 0.0f) {
                return true;
            }
            float max = Math.max(0.0f, this.L - cvVar.getTop()) + cvVar.getY();
            canvas.saveLayerAlpha(cvVar.getX(), cvVar.getY(), cvVar.getX() + cvVar.getWidth(), cvVar.getY() + cvVar.getHeight(), 255, 31);
            canvas.save();
            canvas.translate(0.0f, Math.min((cvVar.getY() + cvVar.getHeight()) - max, getListViewTop()) * (1.0f - cvVar.getAlpha()));
            canvas.clipRect(0.0f, max, getWidth(), getHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            RectF rectF = bm.P;
            rectF.set(0.0f, max, getWidth(), bm.M(12.0f) + max);
            ue3 ue3Var = this.J;
            ue3Var.q(canvas, rectF, 1, 1.0f);
            rectF.set(0.0f, (cvVar.getY() + cvVar.getHeight()) - bm.M(12.0f), getWidth(), cvVar.getHeight() + cvVar.getBottom());
            ue3Var.q(canvas, rectF, 3, 1.0f);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final boolean e() {
        TLRPC.InputGroupCall inputGroupCall;
        TLRPC.GroupCall groupCall;
        if (getDefaultPeerId() >= 0 || getDefaultPeerId() == this.N) {
            long j = this.N;
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = this.O;
            if (i >= 0) {
                if (j == znc.h(i2).e()) {
                    return true;
                }
                return false;
            }
            eh6 eh6Var = this.Q;
            if (eh6Var != null && (inputGroupCall = this.P) != null && inputGroupCall.id == eh6Var.j() && (groupCall = this.Q.s) != null && groupCall.creator) {
                return true;
            }
            return bf2.w(14, pk7.u1(i2).M0(Long.valueOf(-this.N)));
        }
        return false;
    }

    public final Integer f(Long l) {
        this.e0.run();
        this.S = l.longValue();
        b41 I = new j41(this.b, new n83()).I(2131624225, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        long j = 0;
        this.S = 0L;
        this.T = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        eh6 eh6Var = this.Q;
        if (eh6Var != null) {
            j = eh6Var.m();
        }
        if (getDefaultPeerId() == this.N && e()) {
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
        cv cvVar = this.c;
        int height = cvVar.getHeight();
        for (int i = 0; i < cvVar.getChildCount(); i++) {
            height = Math.min(cvVar.getChildAt(i).getTop(), height);
        }
        return height;
    }

    public int getMessagesCount() {
        return this.r.size();
    }

    public long getStarsCount() {
        return this.R + this.S;
    }

    public int getUnreadMessagesCount() {
        long m;
        int i = 0;
        if (this.G < 0) {
            return 0;
        }
        eh6 eh6Var = this.Q;
        if (eh6Var == null) {
            m = 0;
        } else {
            m = eh6Var.m();
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                ug6 ug6Var = (ug6) arrayList.get(i);
                int i3 = ug6Var.a;
                if (i3 >= 0 && i3 > this.G && (ug6Var.b || !ug6Var.e || ug6Var.g >= m)) {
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
        this.e0.run();
        ArrayList arrayList = new ArrayList();
        if (this.U != null) {
            for (int i = 0; i < this.U.size(); i++) {
                TL_phone.groupCallDonor groupcalldonor = (TL_phone.groupCallDonor) this.U.get(i);
                TLRPC.TL_messageReactor tL_messageReactor = new TLRPC.TL_messageReactor();
                tL_messageReactor.anonymous = groupcalldonor.anonymous;
                tL_messageReactor.my = groupcalldonor.my;
                tL_messageReactor.count = (int) groupcalldonor.stars;
                tL_messageReactor.peer_id = groupcalldonor.peer_id;
                arrayList.add(tL_messageReactor);
            }
        }
        long e = znc.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = qi3.n(defaultSendAs);
        }
        m83 m83Var = new m83((byte) 1);
        int i2 = this.O;
        wbb wbbVar = new wbb(getContext(), i2, this.N, null, null, arrayList, !z, true, e, m83Var);
        kf8 kf8Var = (kf8) this;
        wbbVar.F1 = kf8Var;
        wbbVar.H1 = new eg6(kf8Var);
        wbbVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        vg6 vg6Var;
        boolean z3;
        vg6 vg6Var2;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 < arrayList.size()) {
                if (((ug6) arrayList.get(i4)).a != i2) {
                    i4++;
                } else {
                    return;
                }
            } else {
                int i5 = this.O;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                ?? obj = new Object();
                obj.d = i;
                obj.b = z;
                obj.c = j;
                obj.f = tL_textWithEntities;
                obj.g = j2;
                obj.a = i2;
                obj.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = bn5.b(i5, (int) obj.g, 0);
                long j4 = 0;
                int i6 = (obj.g > 0L ? 1 : (obj.g == 0L ? 0 : -1));
                ArrayList arrayList2 = this.s;
                boolean z4 = true;
                if (i6 > 0 && b > 0 && currentTime - obj.d <= b) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList2.size()) {
                            j3 = j4;
                            if (((vg6) arrayList2.get(i7)).b == j) {
                                vg6Var = (vg6) arrayList2.get(i7);
                                break;
                            } else {
                                i7++;
                                j4 = j3;
                            }
                        } else {
                            j3 = j4;
                            vg6Var = null;
                            break;
                        }
                    }
                    if (vg6Var == null) {
                        ?? obj2 = new Object();
                        ArrayList arrayList3 = new ArrayList();
                        obj2.f = arrayList3;
                        obj2.a = i5;
                        obj2.b = j;
                        arrayList3.add(obj);
                        arrayList2.add(0, obj2);
                        z3 = true;
                        vg6Var2 = obj2;
                    } else {
                        vg6Var.f.add(obj);
                        this.f.n1();
                        z3 = false;
                        vg6Var2 = vg6Var;
                    }
                    vg6Var2.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new ig6(this, (byte) 0));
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
                        this.R += j5;
                        i();
                    }
                }
                if (obj.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (obj.a < ((ug6) arrayList.get(size)).a) {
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
                    this.d.g1(0, bm.M(100.0f));
                    int i8 = obj.a;
                    if (i8 > 0) {
                        this.G = i8;
                    }
                }
                invalidate();
                kf8 kf8Var = (kf8) this;
                mp2 mp2Var = kf8Var.j0.y1;
                if (mp2Var != null) {
                    mp2Var.setCount(kf8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && obj.g > j3) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < this.U.size()) {
                            if (qi3.n(((TL_phone.groupCallDonor) this.U.get(i9)).peer_id) == obj.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.U.get(i9);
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
                        if (znc.h(i5).e() != obj.c) {
                            z4 = false;
                        }
                        groupcalldonor.my = z4;
                        groupcalldonor.peer_id = pk7.u1(i5).A1(obj.c);
                        groupcalldonor.stars = j3;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            if (((vg6) arrayList2.get(i10)).b == obj.c) {
                                ((vg6) arrayList2.get(i10)).b();
                                groupcalldonor.stars += ((vg6) arrayList2.get(i10)).d;
                            }
                        }
                        this.U.add(groupcalldonor);
                    }
                    long j6 = groupcalldonor.stars;
                    long j7 = obj.g;
                    long j8 = j6 + j7;
                    groupcalldonor.stars = j8;
                    h((int) j8, (int) j7, obj.c);
                }
                s();
                if (z2) {
                    fg6 fg6Var = this.h0;
                    bm.r(fg6Var);
                    bm.h3(fg6Var, 100L);
                }
                eh6 eh6Var = this.Q;
                if (eh6Var != null) {
                    eh6Var.L = arrayList;
                    eh6Var.M = arrayList2;
                    return;
                }
                return;
            }
        }
    }

    public final void l() {
        int i;
        int i2;
        v86 v86Var = this.F;
        if (v86Var != null) {
            bm.r(v86Var);
            this.F = null;
        }
        int currentTime = ConnectionsManager.getInstance(this.O).getCurrentTime();
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        int i3 = 0;
        long j = Long.MAX_VALUE;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            vg6 vg6Var = (vg6) obj;
            ArrayList arrayList2 = vg6Var.f;
            int size2 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                ug6 ug6Var = (ug6) obj2;
                long j2 = ug6Var.g;
                if (j2 > 0) {
                    i2 = currentTime;
                    i4 = Math.max(i4, bn5.b(vg6Var.a, (int) j2, 0) + ug6Var.d);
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
        v86 v86Var2 = new v86(this, (byte) 5);
        this.F = v86Var2;
        bm.h3(v86Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = znc.h(i2).i();
        final TLMethod_phone_sendGroupCallMessage tLMethod_phone_sendGroupCallMessage = new TLMethod_phone_sendGroupCallMessage();
        tLMethod_phone_sendGroupCallMessage.call = this.P;
        tLMethod_phone_sendGroupCallMessage.message = tL_textWithEntities;
        int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i4 > 0) {
            tLMethod_phone_sendGroupCallMessage.flags |= 1;
            tLMethod_phone_sendGroupCallMessage.allow_paid_stars = j2;
        }
        tLMethod_phone_sendGroupCallMessage.random_id = Utilities.b.nextLong();
        tLMethod_phone_sendGroupCallMessage.flags |= 2;
        tLMethod_phone_sendGroupCallMessage.send_as = pk7.u1(i2).l1(j);
        ConnectionsManager.getInstance(znc.t0).sendRequest(tLMethod_phone_sendGroupCallMessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                wg6 wg6Var = wg6.this;
                int i5 = i3;
                if (z2) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = pk7.z0(updates, TL_update.TL_updateMessageID.class);
                    int size = z0.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = z0.get(i6);
                        i6++;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        if (tLMethod_phone_sendGroupCallMessage.random_id == tL_updateMessageID.random_id) {
                            int i7 = tL_updateMessageID.id;
                            ArrayList arrayList = wg6Var.r;
                            int size2 = arrayList.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    ug6 ug6Var = (ug6) obj2;
                                    if (ug6Var.a == i5) {
                                        ug6Var.a = i7;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    pk7.u1(wg6Var.O).b4(updates, false);
                } else if (tL_error != null) {
                    bm.g3(new le2(wg6Var, i5, tL_error, j2, j, tL_textWithEntities));
                }
            }
        });
        if (this.U != null && i4 > 0) {
            int i5 = 0;
            while (true) {
                if (i5 < this.U.size()) {
                    if (((TL_phone.groupCallDonor) this.U.get(i5)).my) {
                        groupcalldonor = (TL_phone.groupCallDonor) this.U.get(i5);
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
                groupcalldonor2.peer_id = pk7.u1(i2).A1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(znc.t0).getCurrentTime();
        if (j != this.N && !e()) {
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
        b41 b41Var = this.a0;
        fg6 fg6Var = this.e0;
        if (b41Var == null || !b41Var.m) {
            n83 n83Var = new n83();
            v31 v31Var = new v31(getContext(), n83Var);
            this.b0 = v31Var;
            v31Var.a.f(2131624225, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            z31 z31Var = new z31(n83Var, getContext(), true, false);
            this.c0 = z31Var;
            z31Var.e(wi6.M0(2131744504, null));
            this.c0.b = new fg6((kf8) this, (byte) 0);
            u31 u31Var = new u31(getContext(), n83Var);
            this.d0 = u31Var;
            u31Var.b = 5000L;
            u31Var.setColor(p0c.u0(p0c.pj, n83Var));
            this.c0.addView(this.d0, o6f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
            this.b0.setButton(this.c0);
            b41 f = b41.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = fg6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        bm.r(fg6Var);
        bm.h3(fg6Var, 5000L);
        long j = this.S;
        g58 g58Var = ((kf8) this).j0.A1;
        f58 f58Var = g58Var.a;
        f58Var.c(g58Var);
        if (f58Var.s) {
            f58Var.s = false;
            f58Var.a(1.0f, null);
        }
        ArrayList arrayList = f58Var.e;
        while (arrayList.size() > 4) {
            ((cd9) arrayList.remove(0)).y(true);
        }
        int[] iArr2 = f58Var.f;
        cd9 cd9Var = new cd9(iArr2[Utilities.c.nextInt(iArr2.length)], bm.M(70.0f), bm.M(70.0f));
        cd9Var.N(f58Var);
        cd9Var.F(true);
        cd9Var.G(0);
        cd9Var.start();
        arrayList.add(cd9Var);
        f58Var.invalidate();
        io ioVar = f58Var.c;
        ioVar.a();
        ioVar.t("+".concat(wi6.E(j, ',')), true, true);
        d58 d58Var = f58Var.d;
        bm.r(d58Var);
        bm.h3(d58Var, 1500L);
        g58Var.getLocationInWindow(g58Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - g58Var.E;
        int i = (j2 > 100L ? 1 : (j2 == 100L ? 0 : -1));
        float f2 = g58Var.F;
        if (i < 0) {
            g58Var.F = f2 + 0.5f;
        } else {
            g58Var.F = Utilities.i(1.0f - (((float) (j2 - 100)) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.b0((g58Var.getWidth() / 2.0f) + iArr[0], (g58Var.getHeight() / 2.0f) + iArr[1], Utilities.i(g58Var.F, 0.9f, 0.3f));
            g58Var.F = 0.0f;
            g58Var.E = currentTimeMillis;
        }
        i();
    }

    @Override
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            fg6 fg6Var = this.W;
            bm.r(fg6Var);
            bm.g3(fg6Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.P != null) {
            bm.r(this.W);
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
        TLRPC.InputGroupCall inputGroupCall2 = this.P;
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
        TLRPC.InputGroupCall inputGroupCall3 = this.P;
        int i = xw7.I2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            xw7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            xw7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            fg6 fg6Var = this.W;
            if (inputGroupCall == null) {
                bm.r(fg6Var);
                return z;
            }
            fg6Var.run();
        }
        return z;
    }

    public final float r() {
        cv cvVar = this.c;
        return Math.max(Math.max(0.0f, this.L - cvVar.getTop()), getListViewContentTop()) + cvVar.getY();
    }

    public final void s() {
        tg6 tg6Var;
        vg6 vg6Var;
        pg6 pg6Var;
        ug6 ug6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.U;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new t23((byte) 29));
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
            hashMap.put(Long.valueOf(qi3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
        }
        int i6 = 0;
        while (true) {
            cv cvVar = this.c;
            if (i6 >= cvVar.getChildCount()) {
                break;
            }
            View childAt = cvVar.getChildAt(i6);
            if ((childAt instanceof pg6) && (ug6Var = (pg6Var = (pg6) childAt).L) != null) {
                int d = d(ug6Var.c);
                ug6 ug6Var2 = pg6Var.L;
                if (d != ug6Var2.h) {
                    ug6Var2.h = d;
                    pg6Var.set(ug6Var2);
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
            ug6 ug6Var3 = (ug6) arrayList3.get(i7);
            int d2 = d(ug6Var3.c);
            if (d2 != ug6Var3.h) {
                ug6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            f1c f1cVar = this.f;
            if (i8 >= f1cVar.getChildCount()) {
                break;
            }
            View childAt2 = f1cVar.getChildAt(i8);
            if ((childAt2 instanceof tg6) && (vg6Var = (tg6Var = (tg6) childAt2).f) != null) {
                int d3 = d(vg6Var.b);
                vg6 vg6Var2 = tg6Var.f;
                if (d3 != vg6Var2.e) {
                    vg6Var2.e = d3;
                    tg6Var.set(vg6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i < arrayList4.size()) {
                vg6 vg6Var3 = (vg6) arrayList4.get(i);
                int d4 = d(vg6Var3.b);
                if (d4 != vg6Var3.e) {
                    vg6Var3.e = d4;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setAllowTouches(boolean z) {
        this.H = z;
    }

    public void setLivePlayer(eh6 eh6Var) {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        if (this.Q == null) {
            z = true;
        } else {
            z = false;
        }
        this.Q = eh6Var;
        if (z && eh6Var != null && (arrayList = eh6Var.L) != null && (arrayList2 = eh6Var.M) != null && arrayList != (arrayList3 = this.r) && arrayList2 != (arrayList4 = this.s) && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            arrayList3.addAll(eh6Var.L);
            arrayList4.addAll(eh6Var.M);
            this.e.O(true);
            ConnectionsManager.getInstance(this.O).getCurrentTime();
            Collections.sort(arrayList4, new ig6(this, (byte) 0));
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
        if (z && this.K == (!arrayList.isEmpty())) {
            return;
        }
        boolean isEmpty = arrayList.isEmpty();
        this.K = !isEmpty;
        float f = 1.0f;
        f1c f1cVar = this.f;
        cv cvVar = this.c;
        if (z) {
            ViewPropertyAnimator animate = cvVar.animate();
            if (this.K) {
                M3 = 0.0f;
            } else {
                M3 = bm.M(35.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M3);
            a73 a73Var = a73.h;
            translationY.setInterpolator(a73Var).setUpdateListener(new hg6(this, (byte) 0)).setDuration(420L).start();
            ViewPropertyAnimator animate2 = f1cVar.animate();
            if (this.K) {
                M4 = 0.0f;
            } else {
                M4 = bm.M(35.0f);
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(M4);
            if (!this.K) {
                f = 0.0f;
            }
            translationY2.alpha(f).setInterpolator(a73Var).setDuration(420L).start();
            return;
        }
        if (!isEmpty) {
            M = 0.0f;
        } else {
            M = bm.M(35.0f);
        }
        cvVar.setTranslationY(M);
        if (this.K) {
            M2 = 0.0f;
        } else {
            M2 = bm.M(35.0f);
        }
        f1cVar.setTranslationY(M2);
        if (!this.K) {
            f = 0.0f;
        }
        f1cVar.setAlpha(f);
        invalidate();
    }
}
