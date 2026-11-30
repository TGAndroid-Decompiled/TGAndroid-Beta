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
public final class z9c extends qa9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final aac y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public z9c(aac aacVar, Context context) {
        this.y = aacVar;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z9c.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z9c.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        aac aacVar = this.y;
        int measuredWidth = aacVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / hl.M(72.0f));
            this.w = max;
            r9c r9cVar = aacVar.r;
            if (r9cVar.J != max) {
                r9cVar.x1(max);
                aacVar.K = false;
            }
        }
        if (aacVar.K) {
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
        qu6 d0 = qu6.d0(aacVar.a);
        ArrayList arrayList2 = new ArrayList(d0.t0[0]);
        int size = arrayList2.size();
        arrayList2.addAll(this.n);
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = 1;
            if (i4 >= arrayList2.size()) {
                break;
            }
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i4);
            if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                if (i4 == size) {
                    int i7 = this.x;
                    this.x = i7 + 1;
                    sparseArray.put(i7, -1);
                }
                arrayList.add(stickerSetCovered);
                sparseArray2.put(this.x, stickerSetCovered);
                hashMap.put(stickerSetCovered, Integer.valueOf(this.x));
                int i8 = this.x;
                this.x = i8 + 1;
                int i9 = i5 + 1;
                sparseArray.put(i8, Integer.valueOf(i5));
                if (!stickerSetCovered.covers.isEmpty()) {
                    i6 = (int) Math.ceil(stickerSetCovered.covers.size() / this.w);
                    for (int i10 = i3; i10 < stickerSetCovered.covers.size(); i10++) {
                        sparseArray.put(this.x + i10, stickerSetCovered.covers.get(i10));
                    }
                } else {
                    sparseArray.put(this.x, stickerSetCovered.cover);
                }
                int i11 = 0;
                while (true) {
                    i = this.w * i6;
                    i2 = this.x;
                    if (i11 >= i) {
                        break;
                    }
                    sparseArray2.put(i2 + i11, stickerSetCovered);
                    i11++;
                }
                this.x = i + i2;
                i5 = i9;
            }
            i4++;
            i3 = 0;
        }
        if (this.x != 0) {
            aacVar.K = true;
            aacVar.L = d0.Z();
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
    public final void t(ub9 ub9Var, int i) {
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((p75) view).setText(xd6.M0(2131747483, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((f34) view).setHeight(hl.M(82.0f));
            return;
        }
        ((s6b) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void w(ub9 ub9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = ub9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, ub9Var.a, true);
            return;
        }
        t(ub9Var, i);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        o94 o94Var;
        aac aacVar = this.y;
        trb trbVar = aacVar.Q;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                o94Var = null;
                            } else {
                                o94 o94Var2 = new o94(context, trbVar);
                                o94Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final z9c b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        z9c z9cVar = this.b;
                                        switch (b) {
                                            case 0:
                                                s94 s94Var = (s94) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = s94Var.getStickerSet();
                                                aac aacVar2 = z9cVar.y;
                                                LongSparseArray longSparseArray = aacVar2.d;
                                                LongSparseArray longSparseArray2 = aacVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (s94Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        aacVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    z9cVar.F(stickerSet, s94Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                o94 o94Var3 = (o94) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = o94Var3.getStickerSet();
                                                aac aacVar3 = z9cVar.y;
                                                LongSparseArray longSparseArray3 = aacVar3.d;
                                                LongSparseArray longSparseArray4 = aacVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (o94Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        aacVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    z9cVar.F(stickerSet2, o94Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                o94Var2.getImageView().setLayerNum(3);
                                o94Var = o94Var2;
                            }
                        } else {
                            o94Var = new p75(context, trbVar);
                        }
                    } else {
                        o94Var = new View(context);
                    }
                } else {
                    s94 s94Var = new s94(17, aacVar.Q, this.c, true, true);
                    s94Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final z9c b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            z9c z9cVar = this.b;
                            switch (b) {
                                case 0:
                                    s94 s94Var2 = (s94) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = s94Var2.getStickerSet();
                                    aac aacVar2 = z9cVar.y;
                                    LongSparseArray longSparseArray = aacVar2.d;
                                    LongSparseArray longSparseArray2 = aacVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (s94Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            aacVar2.b.h(stickerSet);
                                            return;
                                        }
                                        z9cVar.F(stickerSet, s94Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    o94 o94Var3 = (o94) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = o94Var3.getStickerSet();
                                    aac aacVar3 = z9cVar.y;
                                    LongSparseArray longSparseArray3 = aacVar3.d;
                                    LongSparseArray longSparseArray4 = aacVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (o94Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            aacVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        z9cVar.F(stickerSet2, o94Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    o94Var = s94Var;
                }
            } else {
                o94Var = new f34(context);
            }
        } else {
            r24 r24Var = new r24(context, false, trbVar, (byte) 3);
            r24Var.getImageView().m0(3);
            o94Var = r24Var;
        }
        return new ub9(o94Var);
    }
}
