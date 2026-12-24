package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tlgen.TLMethod_messages_getAttachedStickers;
public final class zjb extends View implements h0c {
    public static Object J;
    public static Vector K;
    public float E;
    public int F;
    public CharSequence G;
    public int H;
    public ValueAnimator I;
    public final n83 a;
    public final TextPaint b;
    public final PorterDuffColorFilter c;
    public StaticLayout d;
    public float e;
    public xm f;
    public final ci6 h;
    private final Path n;
    public final ArrayList r;
    public final ArrayList s;
    public boolean w;
    public boolean x;
    public final Object y;

    public zjb(Context context, int i, TLObject tLObject, Object obj, boolean z, ArrayList arrayList, n83 n83Var) {
        super(context);
        Vector vector;
        this.H = -12;
        this.a = n83Var;
        setMinimumWidth(bm.M(196.0f));
        setPadding(bm.M(13.0f), bm.M(8.0f), bm.M(13.0f), bm.M(8.0f));
        int i2 = p0c.c6;
        tx9 W = p0c.W(p0c.u0(i2, n83Var), 0, 8);
        n1c M = r1c.M(i2);
        setBackground(W);
        r1c.j(this, W, null, M, n83Var);
        setClickable(true);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        textPaint.setTextSize(bm.M(13.0f));
        int i3 = p0c.y8;
        textPaint.setColor(p0c.u0(i3, n83Var));
        this.c = new PorterDuffColorFilter(p0c.u0(i3, n83Var), PorterDuff.Mode.SRC_IN);
        ci6 ci6Var = new ci6(n83Var);
        this.h = ci6Var;
        ci6Var.setCallback(this);
        ci6Var.g(p0c.p1(0.2f, -1), p0c.p1(0.05f, -1));
        Path path = new Path();
        this.n = path;
        ci6Var.m(path);
        ci6Var.k(4.0f);
        boolean[] zArr = {true};
        this.y = obj;
        if (z) {
            this.r = new ArrayList();
            this.s = new ArrayList();
            this.w = false;
            this.x = false;
            TLMethod_messages_getAttachedStickers tLMethod_messages_getAttachedStickers = new TLMethod_messages_getAttachedStickers();
            if (tLObject instanceof TLRPC.Photo) {
                TLRPC.Photo photo = (TLRPC.Photo) tLObject;
                TLRPC.TL_inputStickeredMediaPhoto tL_inputStickeredMediaPhoto = new TLRPC.TL_inputStickeredMediaPhoto();
                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                tL_inputStickeredMediaPhoto.id = tL_inputPhoto;
                tL_inputPhoto.id = photo.id;
                tL_inputPhoto.access_hash = photo.access_hash;
                byte[] bArr = photo.file_reference;
                tL_inputPhoto.file_reference = bArr;
                if (bArr == null) {
                    tL_inputPhoto.file_reference = new byte[0];
                }
                tLMethod_messages_getAttachedStickers.media = tL_inputStickeredMediaPhoto;
            } else if (tLObject instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) tLObject;
                TLRPC.TL_inputStickeredMediaDocument tL_inputStickeredMediaDocument = new TLRPC.TL_inputStickeredMediaDocument();
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputStickeredMediaDocument.id = tL_inputDocument;
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                byte[] bArr2 = document.file_reference;
                tL_inputDocument.file_reference = bArr2;
                if (bArr2 == null) {
                    tL_inputDocument.file_reference = new byte[0];
                }
                tLMethod_messages_getAttachedStickers.media = tL_inputStickeredMediaDocument;
            }
            jv0 jv0Var = new jv0(this, obj, arrayList, zArr, i);
            if (J == obj && (vector = K) != null) {
                zArr[0] = false;
                jv0Var.run(vector, null);
                return;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getAttachedStickers, new fi(obj, i, tLMethod_messages_getAttachedStickers, jv0Var, (byte) 10));
            return;
        }
        this.w = true;
        this.x = false;
        ArrayList arrayList2 = new ArrayList();
        this.s = arrayList2;
        arrayList2.addAll(arrayList);
        if (this.s.size() == 1) {
            uz6.e0(i).n0((TLRPC.InputStickerSet) this.s.get(0), 0, false, false, new yjb(this, (byte) 0));
            return;
        }
        set(this.s.size());
        a(false);
    }

    private void set(TLRPC.StickerSetCovered stickerSetCovered) {
        CharSequence charSequence;
        String M0;
        SpannableString spannableString = new SpannableString("x " + stickerSetCovered.set.title);
        spannableString.setSpan(new fs4(p0c.Rc, this.h.a), 0, spannableString.length(), 33);
        spannableString.setSpan(new vkc(bm.o()), 0, spannableString.length(), 33);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null && (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered)) {
            ArrayList<TLRPC.Document> arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i).id == stickerSetCovered.set.thumb_document_id) {
                    document = arrayList.get(i);
                }
            }
            if (document == null && !arrayList.isEmpty()) {
                document = arrayList.get(0);
            }
        }
        if (document != null) {
            spannableString.setSpan(new bn(document, this.b.getFontMetricsInt()), 0, 1, 33);
            charSequence = spannableString;
        } else {
            charSequence = spannableString.subSequence(2, spannableString.length());
        }
        if (this.w) {
            if (this.x) {
                M0 = wi6.M0(2131744173, null);
            } else {
                M0 = wi6.M0(2131744178, null);
            }
        } else {
            M0 = wi6.M0(2131744170, null);
        }
        setText(bm.K2(M0, charSequence, "%s"));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z) {
            boolean z2 = false;
            this.I = ValueAnimator.ofFloat(this.E, 1.0f);
            if (this.d == null || Math.abs(getMeasuredHeight() - (getPaddingBottom() + (this.d.getHeight() + getPaddingTop()))) > bm.M(3.0f)) {
                z2 = true;
            }
            this.I.addUpdateListener(new k30((byte) 9, this, z2));
            this.I.setInterpolator(a73.h);
            this.I.setStartDelay(150L);
            this.I.setDuration(400L);
            this.I.start();
            return;
        }
        this.E = 1.0f;
        invalidate();
        post(new mcb(this, (byte) 13));
    }

    public final void b(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        set(tL_messages_stickerSet);
        a(false);
    }

    public final void c(TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        int size;
        if (!(tLObject instanceof Vector)) {
            return;
        }
        Vector vector = (Vector) tLObject;
        J = obj;
        K = vector;
        int i3 = 0;
        while (true) {
            int size2 = vector.objects.size();
            arrayList2 = this.s;
            arrayList3 = this.r;
            if (i3 >= size2) {
                break;
            }
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(i3);
            arrayList3.add(stickerSetCovered);
            TLRPC.StickerSet stickerSet = stickerSetCovered.set;
            if (stickerSet != null) {
                arrayList2.add(uz6.c0(stickerSet));
                TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                if (stickerSet2.emojis) {
                    this.w = true;
                } else if (!stickerSet2.masks) {
                    this.x = true;
                }
            }
            i3++;
        }
        if (arrayList != null) {
            i2 = arrayList.size();
        } else {
            i2 = 0;
        }
        if (arrayList3 == null) {
            size = 0;
        } else {
            size = arrayList3.size();
        }
        int i4 = i2 + size;
        if (arrayList2 != null && arrayList != null && !arrayList.isEmpty()) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) arrayList.get(i5);
                long j = inputStickerSet.id;
                int i6 = 0;
                while (true) {
                    if (i6 < arrayList2.size()) {
                        if (((TLRPC.InputStickerSet) arrayList2.get(i6)).id != j) {
                            i6++;
                        }
                    } else {
                        arrayList2.add(inputStickerSet);
                        break;
                    }
                }
            }
            this.w = true;
        }
        if (i4 == 1) {
            if (arrayList3.size() >= 1) {
                set((TLRPC.StickerSetCovered) arrayList3.get(0));
            } else if (arrayList != null && arrayList.size() >= 1) {
                zArr[0] = false;
                uz6.e0(i).n0((TLRPC.InputStickerSet) arrayList.get(0), 0, false, false, new yjb(this, (byte) 1));
                return;
            } else {
                set(0);
            }
        } else {
            set(i4);
        }
        a(zArr[0]);
    }

    public final void d(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        set(tL_messages_stickerSet);
        a(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float f = this.E;
        if (f < 1.0f) {
            ci6 ci6Var = this.h;
            ci6Var.setAlpha((int) ((1.0f - f) * 255.0f));
            this.n.rewind();
            Path path = this.n;
            float paddingLeft = getPaddingLeft();
            float paddingTop = getPaddingTop();
            float measuredWidth = getMeasuredWidth() - getPaddingRight();
            int paddingTop2 = getPaddingTop();
            Path.Direction direction = Path.Direction.CW;
            path.addRect(paddingLeft, paddingTop, measuredWidth, bm.M(12.0f) + paddingTop2, direction);
            this.n.addRect(getPaddingLeft(), bm.M(16.0f) + getPaddingTop(), (((getMeasuredWidth() - getPaddingRight()) - getPaddingLeft()) * 0.46f) + getPaddingLeft(), bm.M(28.0f) + getPaddingTop(), direction);
            ci6Var.draw(canvas);
            invalidate();
        }
        if (this.d != null) {
            float f2 = 0.0f;
            if (this.E > 0.0f) {
                canvas.save();
                float paddingLeft2 = getPaddingLeft();
                if (!wi6.a0) {
                    f2 = this.e;
                }
                canvas.translate(paddingLeft2 - f2, getPaddingTop());
                this.b.setAlpha((int) (this.E * 255.0f));
                this.d.draw(canvas);
                bn.drawAnimatedEmojis(canvas, this.d, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, this.E, this.c);
                canvas.restore();
            }
        }
    }

    public l14 getAlert() {
        ArrayList arrayList = this.s;
        if (arrayList == null) {
            int i = -this.H;
            this.H = i;
            bm.E3(i, this, null);
            cy0.APP_ERROR.a();
            return null;
        }
        return new l14(null, getContext(), this.a, arrayList);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        int height;
        int minimumWidth;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            z = true;
        } else {
            z = false;
        }
        int paddingTop = getPaddingTop();
        int M = bm.M(29.0f);
        StaticLayout staticLayout = this.d;
        if (staticLayout == null) {
            height = bm.M(29.0f);
        } else {
            height = staticLayout.getHeight();
        }
        int paddingBottom = getPaddingBottom() + bm.Y1(this.E, M, height) + paddingTop;
        if (z) {
            minimumWidth = View.MeasureSpec.getSize(i);
        } else {
            minimumWidth = getMinimumWidth();
        }
        setMeasuredDimension(minimumWidth, paddingBottom);
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        if (z) {
            CharSequence charSequence = this.G;
            if (charSequence != null || (this.d != null && this.F != size)) {
                if (charSequence == null) {
                    charSequence = this.d.getText();
                }
                setText(charSequence);
                this.G = null;
                this.F = size;
            }
        }
    }

    public void setText(CharSequence charSequence) {
        float f;
        if (getMeasuredWidth() <= 0) {
            this.G = charSequence;
            return;
        }
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        if (measuredWidth <= 0) {
            this.G = charSequence;
            return;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, this.b, measuredWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        if (staticLayout.getLineCount() > 0) {
            f = this.d.getLineLeft(0);
        } else {
            f = 0.0f;
        }
        this.e = f;
        if (this.d.getLineCount() > 0) {
            this.d.getLineWidth(0);
        }
        this.f = bn.update(0, this, this.f, this.d);
    }

    @Override
    public final void updateColors() {
        try {
            TextPaint textPaint = this.b;
            if (textPaint != null) {
                textPaint.setColor(p0c.u0(p0c.y8, this.a));
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.h && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    private void set(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.Document document;
        CharSequence charSequence;
        String M0;
        if (tL_messages_stickerSet == null) {
            return;
        }
        SpannableString spannableString = new SpannableString("x " + tL_messages_stickerSet.set.title);
        spannableString.setSpan(new fs4(p0c.Rc, this.h.a), 0, spannableString.length(), 33);
        spannableString.setSpan(new vkc(bm.o()), 0, spannableString.length(), 33);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                document = null;
                break;
            } else if (arrayList.get(i).id == tL_messages_stickerSet.set.thumb_document_id) {
                document = arrayList.get(i);
                break;
            } else {
                i++;
            }
        }
        if (document == null && !arrayList.isEmpty()) {
            document = arrayList.get(0);
        }
        if (document != null) {
            spannableString.setSpan(new bn(document, this.b.getFontMetricsInt()), 0, 1, 33);
            charSequence = spannableString;
        } else {
            charSequence = spannableString.subSequence(2, spannableString.length());
        }
        if (!this.w) {
            M0 = wi6.M0(2131744170, null);
        } else if (this.x) {
            M0 = wi6.M0(2131744173, null);
        } else {
            M0 = wi6.M0(2131744178, null);
        }
        setText(bm.K2(M0, charSequence, "%s"));
    }

    private void set(int i) {
        boolean z = this.w;
        ci6 ci6Var = this.h;
        if (!z) {
            setText(bm.R2(wi6.G(i, "StoryContainsStickers", new Object[0]), 0, p0c.u0(p0c.Rc, ci6Var.a), null, null));
        } else if (this.x) {
            setText(bm.R2(wi6.G(i, "StoryContainsStickersEmoji", new Object[0]), 0, p0c.u0(p0c.Rc, ci6Var.a), null, null));
        } else {
            setText(bm.R2(wi6.G(i, "StoryContainsEmoji", new Object[0]), 0, p0c.u0(p0c.Rc, ci6Var.a), null, null));
        }
    }
}
