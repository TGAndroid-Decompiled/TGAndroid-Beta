package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public abstract class wea extends FrameLayout implements h0c, tw7 {
    public static final int c0 = 0;
    public cfa E;
    public vea F;
    public vea G;
    public thb H;
    public int I;
    public boolean J;
    public final fh9 K;
    public final qob L;
    public final jea M;
    public final kea N;
    public final gr9 O;
    public final kea P;
    public final oea Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public Drawable V;
    public boolean W;
    public final View a;
    public long a0;
    public final View b;
    public int b0;
    public final FrameLayout c;
    public final kq d;
    public byte e;
    public nea f;
    public final TextView h;
    public int n;
    public final fea r;
    public final n83 s;
    public final int w;
    public final sea x;
    public final qh4 y;

    public wea(qob qobVar, Context context, kea keaVar, gr9 gr9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new kea();
        this.N = keaVar;
        this.O = gr9Var;
        n83 n83Var = qobVar.E;
        this.s = n83Var;
        this.L = qobVar;
        this.w = qobVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        r1c.X(textView, p0c.d5, n83Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(21.0f), bm.M(6.0f), bm.M(21.0f), bm.M(8.0f));
        oea oeaVar = new oea(this, getContext());
        this.Q = oeaVar;
        fea feaVar = new fea(this, context, n83Var);
        this.r = feaVar;
        feaVar.setClipToPadding(false);
        this.K = new fh9(feaVar, true);
        qh4 qh4Var = new qh4(0, feaVar);
        this.y = qh4Var;
        feaVar.setLayoutManager(qh4Var);
        feaVar.setNestedScrollingEnabled(true);
        sea seaVar = new sea(this);
        this.x = seaVar;
        feaVar.setAdapter(seaVar);
        addView(feaVar);
        this.d = new kq(feaVar, (byte) 13);
        feaVar.setOnScrollListener(new eq7(this, (byte) 23));
        feaVar.setOnItemClickListener(new l0(this, qobVar, (byte) 21));
        feaVar.setOnItemLongClickListener(new iea(this, qobVar));
        seaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = p0c.b5;
        int u0 = p0c.u0(i, n83Var);
        this.b0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, o6f.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        r1c.h(i, n83Var, view2);
        frameLayout.addView(view2, o6f.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(oeaVar);
        frameLayout.addView(textView);
        jea jeaVar = new jea(this, getContext(), n83Var);
        this.M = jeaVar;
        jeaVar.setHint(wi6.M0(2131745426, null));
        frameLayout.addView(jeaVar, o6f.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        vea veaVar;
        int i2;
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) pk7.u1(i).g0.x.f(storyItem.dialogId);
            if (sparseArray == null) {
                veaVar = null;
            } else {
                veaVar = (vea) sparseArray.get(storyItem.id);
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                i2 = 0;
            } else {
                i2 = storyViews.views_count;
            }
            if (veaVar != null) {
                if (veaVar.a != i2) {
                    veaVar.d();
                } else {
                    return;
                }
            }
            vea veaVar2 = new vea(i, j, storyItem);
            veaVar2.c();
            if (sparseArray == null) {
                kp6 kp6Var = pk7.u1(i).g0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                kp6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, veaVar2);
        }
    }

    public final void a() {
        if (this.F != null && this.y.M0() > this.x.c.size() - 10) {
            this.F.c();
        }
    }

    public final boolean b(TL_stories.StoryView storyView) {
        hkb hkbVar;
        zlb zlbVar;
        if (storyView != null) {
            int i = this.w;
            if (pk7.u1(i).Q1().M(storyView) || pk7.u1(i).z0.indexOfKey(storyView.user_id) >= 0) {
                return false;
            }
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(storyView.user_id));
            cfa cfaVar = this.E;
            if (cfaVar != null) {
                TL_stories.StoryItem storyItem = cfaVar.a;
                if (storyItem != null) {
                    if (storyItem.parsedPrivacy == null) {
                        storyItem.parsedPrivacy = new zlb(i, storyItem.privacy);
                    }
                    return this.E.a.parsedPrivacy.b(Z1);
                }
                xhb xhbVar = cfaVar.b;
                if (xhbVar != null && (hkbVar = xhbVar.c) != null && (zlbVar = hkbVar.E0) != null) {
                    return zlbVar.b(Z1);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void c(vea veaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        sea seaVar = this.x;
        int size = seaVar.c.size();
        kea keaVar = this.P;
        if (TextUtils.isEmpty(keaVar.c) && !keaVar.b) {
            h();
        }
        seaVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = veaVar.i;
            if (veaVar == this.F && this.I < arrayList.size()) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = this.I; i < arrayList.size(); i++) {
                    TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                        storyItem.dialogId = qi3.n(tL_storyReactionPublicRepost.peer_id);
                        arrayList2.add(storyItem);
                    }
                }
                this.I = arrayList.size();
                if (!arrayList2.isEmpty()) {
                    this.H.F(arrayList2);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int U;
        float f;
        int i3 = 0;
        if (i == xw7.D5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = pk7.u1(i4).g0.x(znc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            cfa cfaVar = this.E;
                            cfaVar.b = null;
                            cfaVar.a = storyItem;
                            f(this.a0, cfaVar);
                            return;
                        }
                        i3++;
                    }
                }
            }
        } else if (i != xw7.d3) {
        } else {
            while (true) {
                fea feaVar = this.r;
                if (i3 < feaVar.getChildCount()) {
                    View childAt = feaVar.getChildAt(i3);
                    if ((childAt instanceof ee9) && (U = RecyclerView.U(childAt)) >= 0) {
                        sea seaVar = this.x;
                        if (U < seaVar.c.size()) {
                            ee9 ee9Var = (ee9) childAt;
                            if (b(((pea) seaVar.c.get(U)).b)) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            ee9Var.a(true, f);
                        }
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        fea feaVar;
        int paddingTop;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            feaVar = this.r;
            if (i2 >= feaVar.getChildCount()) {
                break;
            }
            View childAt = feaVar.getChildAt(i2);
            int V = RecyclerView.V(childAt);
            if (V < i || i == -1) {
                view = childAt;
                i = V;
            }
            i2++;
        }
        if (i == 0) {
            paddingTop = (int) Math.max(0.0f, view.getY());
        } else if (i > 0) {
            paddingTop = 0;
        } else {
            paddingTop = feaVar.getPaddingTop();
        }
        FrameLayout frameLayout = this.c;
        float f = paddingTop;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            zea zeaVar = (zea) this;
            int intValue = ((Integer) zeaVar.getTag()).intValue();
            dfa dfaVar = zeaVar.d0.e;
            xea xeaVar = dfaVar.h;
            if (intValue == dfaVar.F.getCurrentItem()) {
                xeaVar.setAlpha(Utilities.i(f / dfaVar.d, 1.0f, 0.0f));
                xeaVar.setTranslationY((-(dfaVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-bm.M(6.0f), paddingTop, bm.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != feaVar.getPaddingTop()) {
                int i3 = (frameLayout.getTranslationY() > (feaVar.getPaddingTop() / 2.0f) ? 1 : (frameLayout.getTranslationY() == (feaVar.getPaddingTop() / 2.0f) ? 0 : -1));
                kq kqVar = this.d;
                if (i3 > 0) {
                    kqVar.z((int) (-(feaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    kqVar.z((int) frameLayout.getTranslationY());
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r) {
            canvas.save();
            canvas.clipRect(0, bm.M(this.e), getMeasuredWidth(), getMeasuredHeight());
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        vea veaVar = this.F;
        if (veaVar != null) {
            veaVar.r.remove(this);
        }
        vea veaVar2 = this.G;
        this.F = veaVar2;
        if (veaVar2 == null) {
            return;
        }
        ArrayList arrayList = veaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, cfa cfaVar) {
        this.a0 = j;
        this.E = cfaVar;
        h();
        g(false);
        if (cfaVar != null && cfaVar.a != null) {
            vy7 n = vy7.n(this.w);
            int i = cfaVar.a.id;
            if (j == n.getUserConfig().e()) {
                vy7.l0.b(new py7(n, i, (byte) 5));
            }
        }
    }

    public final void g(boolean z) {
        int i;
        kea keaVar = this.P;
        boolean z2 = keaVar.b;
        oea oeaVar = this.Q;
        if (z2 != oeaVar.s || !z) {
            ValueAnimator valueAnimator = oeaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                oeaVar.x.cancel();
            }
            oeaVar.s = z2;
            if (!z) {
                oeaVar.r = 1.0f;
                oeaVar.invalidate();
            } else {
                oeaVar.e.set(oeaVar.n);
                oeaVar.f = oeaVar.c.getAlpha();
                oeaVar.h = oeaVar.d.getAlpha();
                oeaVar.r = 0.0f;
                oeaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                oeaVar.x = ofFloat;
                ofFloat.addUpdateListener(new bca(oeaVar, (byte) 2));
                oeaVar.x.addListener(new o29(oeaVar, (byte) 18));
                oeaVar.x.setDuration(250L);
                oeaVar.x.setInterpolator(a73.f);
                oeaVar.x.start();
            }
        }
        boolean z3 = keaVar.a;
        vl9 vl9Var = oeaVar.w;
        if (z3) {
            vea veaVar = this.F;
            if (veaVar != null && veaVar.f) {
                i = 2131231935;
            } else {
                i = 2131231930;
            }
        } else {
            i = 2131231933;
        }
        vl9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wea.h():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        vea veaVar = this.F;
        if (veaVar != null) {
            ArrayList arrayList = veaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        xw7.f(i).b(this, xw7.D5);
        xw7.f(i).b(this, xw7.d3);
        setTag(2131296353, new dz(this, (byte) 20));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        vea veaVar = this.F;
        if (veaVar != null) {
            veaVar.r.remove(this);
        }
        int i = this.w;
        xw7.f(i).n(this, xw7.D5);
        xw7.f(i).n(this, xw7.d3);
        setTag(2131296353, null);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getY() < this.c.getTranslationY()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getY() < this.c.getTranslationY()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListBottomPadding(float f) {
        fea feaVar = this.r;
        if (f != feaVar.getPaddingBottom()) {
            feaVar.setPadding(0, (int) f, 0, 0);
            feaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override
    public final void updateColors() {
        try {
            int u0 = p0c.u0(p0c.b5, this.s);
            View view = this.a;
            if (view != null && u0 != this.b0) {
                this.b0 = u0;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
