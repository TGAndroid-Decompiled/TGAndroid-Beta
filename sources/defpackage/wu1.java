package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class wu1 implements tj8 {
    public final TL_iv.RichMessage a;
    public final ArrayList b;
    public final k97 c;

    public wu1(TL_iv.RichMessage richMessage, ArrayList arrayList, k97 k97Var) {
        this.a = richMessage;
        this.b = arrayList;
        this.c = k97Var;
    }

    @Override
    public final boolean a(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    TLRPC.Document b = ux.b(this.a, ((TL_iv.pageBlockVideo) pageBlock).video_id);
                    if (b != null) {
                        return k97.K4(b);
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final File b(int i) {
        TLRPC.Document b;
        TLRPC.PhotoSize x;
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
                TL_iv.RichMessage richMessage = this.a;
                if (z) {
                    TLRPC.Photo f = ux.f(richMessage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                    if (f != null && (x = df4.x(f.sizes, ul.Z0(false), false, null, false)) != null) {
                        return ux.c(x);
                    }
                } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (b = ux.b(richMessage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                    return ux.c(b);
                }
            }
        }
        return null;
    }

    @Override
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = df4.x(((TLRPC.Photo) d).sizes, ul.Z0(false), false, null, false);
        }
        return df4.s(null, d);
    }

    @Override
    public final TLObject d(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
                TL_iv.RichMessage richMessage = this.a;
                if (z) {
                    return ux.f(richMessage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                }
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    return ux.b(richMessage, ((TL_iv.pageBlockVideo) pageBlock).video_id);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean e(int i) {
        return false;
    }

    @Override
    public final TLRPC.PhotoSize f(TLObject tLObject, int[] iArr) {
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize x = df4.x(((TLRPC.Photo) tLObject).sizes, ul.Z0(false), false, null, false);
            if (x != null) {
                int i = x.size;
                iArr[0] = i;
                if (i == 0) {
                    iArr[0] = -1;
                }
                return x;
            }
            iArr[0] = -1;
            return null;
        }
        if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            TLRPC.PhotoSize x2 = df4.x(document.thumbs, 320, false, null, true);
            if (x2 == null) {
                x2 = df4.x(document.thumbs, 90, false, null, false);
            }
            if (x2 != null) {
                int i2 = x2.size;
                iArr[0] = i2;
                if (i2 == 0) {
                    iArr[0] = -1;
                }
                return x2;
            }
            iArr[0] = -1;
        }
        return null;
    }

    @Override
    public final Object g() {
        return this.c;
    }

    @Override
    public final TL_iv.PageBlock get(int i) {
        return (TL_iv.PageBlock) this.b.get(i);
    }

    @Override
    public final List getAll() {
        return this.b;
    }

    @Override
    public final void h(TL_iv.PageBlock pageBlock) {
        gs9 gs9Var = this.c.y2;
        if (gs9Var != null) {
            ArrayList arrayList = gs9Var.g;
            if (pageBlock != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    cr9 cr9Var = (cr9) arrayList.get(i);
                    if (cr9Var instanceof tr9) {
                        tr9 tr9Var = (tr9) cr9Var;
                        ArrayList arrayList2 = tr9Var.a0;
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            if (((wq9) arrayList2.get(i2)).b == pageBlock) {
                                int max = Math.max(0, Math.min(i2, arrayList2.size() - 1));
                                ValueAnimator valueAnimator = tr9Var.n0;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    tr9Var.n0 = null;
                                }
                                if (tr9Var.d0 != max || tr9Var.e0 != 0.0f) {
                                    tr9Var.d0 = max;
                                    tr9Var.e0 = 0.0f;
                                    tr9Var.f0 = false;
                                    tr9Var.g0 = false;
                                    View view = tr9Var.Y;
                                    if (view != null) {
                                        view.invalidate();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        continue;
                    }
                }
            }
        }
    }

    @Override
    public final CharSequence i(int i) {
        return null;
    }

    @Override
    public final int j() {
        return this.b.size();
    }
}
