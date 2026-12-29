package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class x4f extends bh9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final y4f y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public x4f(y4f y4fVar, Context context) {
        this.y = y4fVar;
        this.c = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x4f.E(int, android.view.View, boolean):void");
    }

    public final void F(defpackage.juc r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x4f.F(juc, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        y4f y4fVar = this.y;
        int measuredWidth = y4fVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / nm.M(72.0f));
            this.w = max;
            r4f r4fVar = y4fVar.r;
            if (r4fVar.J != max) {
                r4fVar.x1(max);
                y4fVar.N = false;
            }
        }
        if (y4fVar.N) {
            return;
        }
        SparseArray sparseArray = this.d;
        sparseArray.clear();
        SparseArray sparseArray2 = this.f;
        sparseArray2.clear();
        HashMap hashMap = this.h;
        hashMap.clear();
        ArrayList arrayList = this.e;
        arrayList.clear();
        this.x = 0;
        zz6 e0 = zz6.e0(y4fVar.a);
        ArrayList arrayList2 = new ArrayList(e0.w0[0]);
        int size = arrayList2.size();
        arrayList2.addAll(this.n);
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = 1;
            if (i4 >= arrayList2.size()) {
                break;
            }
            juc jucVar = (juc) arrayList2.get(i4);
            if (!jucVar.covers.isEmpty() || jucVar.cover != null) {
                if (i4 == size) {
                    int i7 = this.x;
                    this.x = i7 + 1;
                    sparseArray.put(i7, -1);
                }
                arrayList.add(jucVar);
                sparseArray2.put(this.x, jucVar);
                hashMap.put(jucVar, Integer.valueOf(this.x));
                int i8 = this.x;
                this.x = i8 + 1;
                int i9 = i5 + 1;
                sparseArray.put(i8, Integer.valueOf(i5));
                if (!jucVar.covers.isEmpty()) {
                    i6 = (int) Math.ceil(jucVar.covers.size() / this.w);
                    for (int i10 = i3; i10 < jucVar.covers.size(); i10++) {
                        sparseArray.put(this.x + i10, jucVar.covers.get(i10));
                    }
                } else {
                    sparseArray.put(this.x, jucVar.cover);
                }
                int i11 = 0;
                while (true) {
                    i = this.w * i6;
                    i2 = this.x;
                    if (i11 >= i) {
                        break;
                    }
                    sparseArray2.put(i2 + i11, jucVar);
                    i11++;
                }
                this.x = i + i2;
                i5 = i9;
            }
            i4++;
            i3 = 0;
        }
        if (this.x != 0) {
            y4fVar.N = true;
            y4fVar.O = e0.a0();
        }
        f();
    }

    @Override
    public final int b() {
        return this.x + 1;
    }

    @Override
    public final int d(int i) {
        if (i == this.x) {
            return 3;
        }
        Object obj = this.d.get(i);
        if (obj != null) {
            if (obj instanceof TLRPC.Document) {
                return 0;
            }
            if (obj.equals(-1)) {
                return 4;
            }
            return 2;
        }
        return 1;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((kd5) view).setText(fj6.M0(2131747296, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((z54) view).setHeight(nm.M(82.0f));
            return;
        }
        ((qcb) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void w(ci9 ci9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = ci9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, ci9Var.a, true);
            return;
        }
        t(ci9Var, i);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        vc4 vc4Var;
        y4f y4fVar = this.y;
        ule uleVar = y4fVar.T;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                vc4Var = null;
                            } else {
                                vc4 vc4Var2 = new vc4(context, uleVar);
                                vc4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final x4f b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        x4f x4fVar = this.b;
                                        switch (b) {
                                            case 0:
                                                yc4 yc4Var = (yc4) view.getParent();
                                                juc stickerSet = yc4Var.getStickerSet();
                                                y4f y4fVar2 = x4fVar.y;
                                                LongSparseArray longSparseArray = y4fVar2.d;
                                                LongSparseArray longSparseArray2 = y4fVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (yc4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        y4fVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    x4fVar.F(stickerSet, yc4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                vc4 vc4Var3 = (vc4) view.getParent();
                                                juc stickerSet2 = vc4Var3.getStickerSet();
                                                y4f y4fVar3 = x4fVar.y;
                                                LongSparseArray longSparseArray3 = y4fVar3.d;
                                                LongSparseArray longSparseArray4 = y4fVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (vc4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        y4fVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    x4fVar.F(stickerSet2, vc4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                vc4Var2.getImageView().setLayerNum(3);
                                vc4Var = vc4Var2;
                            }
                        } else {
                            vc4Var = new kd5(context, uleVar);
                        }
                    } else {
                        vc4Var = new View(context);
                    }
                } else {
                    yc4 yc4Var = new yc4(17, y4fVar.T, this.c, true, true);
                    yc4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final x4f b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            x4f x4fVar = this.b;
                            switch (b) {
                                case 0:
                                    yc4 yc4Var2 = (yc4) view.getParent();
                                    juc stickerSet = yc4Var2.getStickerSet();
                                    y4f y4fVar2 = x4fVar.y;
                                    LongSparseArray longSparseArray = y4fVar2.d;
                                    LongSparseArray longSparseArray2 = y4fVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (yc4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            y4fVar2.b.h(stickerSet);
                                            return;
                                        }
                                        x4fVar.F(stickerSet, yc4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    vc4 vc4Var3 = (vc4) view.getParent();
                                    juc stickerSet2 = vc4Var3.getStickerSet();
                                    y4f y4fVar3 = x4fVar.y;
                                    LongSparseArray longSparseArray3 = y4fVar3.d;
                                    LongSparseArray longSparseArray4 = y4fVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (vc4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            y4fVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        x4fVar.F(stickerSet2, vc4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    vc4Var = yc4Var;
                }
            } else {
                vc4Var = new z54(context);
            }
        } else {
            l54 l54Var = new l54(context, false, uleVar, (byte) 3);
            l54Var.getImageView().k0(3);
            vc4Var = l54Var;
        }
        return new ci9(vc4Var);
    }
}
