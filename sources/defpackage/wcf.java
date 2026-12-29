package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
public final class wcf extends or2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public ucf c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public wcf() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new tcf();
        this.c = constantState;
    }

    public static wcf c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            wcf wcfVar = new wcf();
            ThreadLocal threadLocal = sn9.a;
            wcfVar.b = resources.getDrawable(i, theme);
            new vcf(((Drawable) wcfVar.b).getConstantState());
            return wcfVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    wcf wcfVar2 = new wcf();
                    wcfVar2.inflate(resources, xml, asAttributeSet, theme);
                    return wcfVar2;
                }
            } while (next != 1);
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e("VectorDrawableCompat", "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e("VectorDrawableCompat", "parser error", e2);
            return null;
        }
    }

    @Override
    public final boolean canApplyTheme() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.canApplyTheme();
            return false;
        }
        return false;
    }

    public final PorterDuffColorFilter d(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList != null && mode != null) {
            return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        }
        return null;
    }

    @Override
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.s;
        copyBounds(rect);
        if (rect.width() > 0 && rect.height() > 0) {
            ColorFilter colorFilter = this.e;
            if (colorFilter == null) {
                colorFilter = this.d;
            }
            Matrix matrix = this.r;
            canvas.getMatrix(matrix);
            float[] fArr = this.n;
            matrix.getValues(fArr);
            float abs = Math.abs(fArr[0]);
            float abs2 = Math.abs(fArr[4]);
            float abs3 = Math.abs(fArr[1]);
            float abs4 = Math.abs(fArr[3]);
            if (abs3 != 0.0f || abs4 != 0.0f) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (rect.width() * abs));
            int min2 = Math.min(2048, (int) (rect.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                canvas.translate(rect.left, rect.top);
                if (isAutoMirrored() && getLayoutDirection() == 1) {
                    canvas.translate(rect.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                rect.offsetTo(0, 0);
                ucf ucfVar = this.c;
                Bitmap bitmap = ucfVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != ucfVar.f.getHeight()) {
                    ucfVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    ucfVar.k = true;
                }
                boolean z = this.h;
                ucf ucfVar2 = this.c;
                if (!z) {
                    ucfVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(ucfVar2.f);
                    tcf tcfVar = ucfVar2.b;
                    tcfVar.a(tcfVar.g, tcf.p, canvas2, min, min2);
                } else if (ucfVar2.k || ucfVar2.g != ucfVar2.c || ucfVar2.h != ucfVar2.d || ucfVar2.j != ucfVar2.e || ucfVar2.i != ucfVar2.b.getRootAlpha()) {
                    ucf ucfVar3 = this.c;
                    ucfVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(ucfVar3.f);
                    tcf tcfVar2 = ucfVar3.b;
                    tcfVar2.a(tcfVar2.g, tcf.p, canvas3, min, min2);
                    ucf ucfVar4 = this.c;
                    ucfVar4.g = ucfVar4.c;
                    ucfVar4.h = ucfVar4.d;
                    ucfVar4.i = ucfVar4.b.getRootAlpha();
                    ucfVar4.j = ucfVar4.e;
                    ucfVar4.k = false;
                }
                ucf ucfVar5 = this.c;
                if (ucfVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (ucfVar5.l == null) {
                        Paint paint2 = new Paint();
                        ucfVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    ucfVar5.l.setAlpha(ucfVar5.b.getRootAlpha());
                    ucfVar5.l.setColorFilter(colorFilter);
                    paint = ucfVar5.l;
                }
                canvas.drawBitmap(ucfVar5.f, (Rect) null, rect, paint);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override
    public final int getAlpha() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getAlpha();
        }
        return this.c.b.getRootAlpha();
    }

    @Override
    public final int getChangingConfigurations() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.c.getChangingConfigurations();
    }

    @Override
    public final ColorFilter getColorFilter() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getColorFilter();
        }
        return this.e;
    }

    @Override
    public final Drawable.ConstantState getConstantState() {
        if (((Drawable) this.b) != null && Build.VERSION.SDK_INT >= 24) {
            return new vcf(((Drawable) this.b).getConstantState());
        }
        this.c.a = getChangingConfigurations();
        return this.c;
    }

    @Override
    public final int getIntrinsicHeight() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return (int) this.c.b.i;
    }

    @Override
    public final int getIntrinsicWidth() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return (int) this.c.b.h;
    }

    @Override
    public final int getOpacity() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Paint.Cap cap;
        int i6;
        Paint.Join join;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        ucf ucfVar = this.c;
        ucfVar.b = new tcf();
        TypedArray d = r4i.d(resources, theme, attributeSet, pf0.b);
        ucf ucfVar2 = this.c;
        tcf tcfVar = ucfVar2.b;
        if (!r4i.c(xmlPullParser, "tintMode")) {
            i = -1;
        } else {
            i = d.getInt(6, -1);
        }
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i != 3) {
            if (i != 5) {
                if (i != 9) {
                    switch (i) {
                        case 14:
                            mode = PorterDuff.Mode.MULTIPLY;
                            break;
                        case 15:
                            mode = PorterDuff.Mode.SCREEN;
                            break;
                        case 16:
                            mode = PorterDuff.Mode.ADD;
                            break;
                    }
                } else {
                    mode = PorterDuff.Mode.SRC_ATOP;
                }
            }
        } else {
            mode = PorterDuff.Mode.SRC_OVER;
        }
        ucfVar2.d = mode;
        ColorStateList colorStateList = null;
        int i7 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            d.getValue(1, typedValue);
            int i8 = typedValue.type;
            if (i8 != 2) {
                if (i8 >= 28 && i8 <= 31) {
                    colorStateList = ColorStateList.valueOf(typedValue.data);
                } else {
                    Resources resources2 = d.getResources();
                    int resourceId = d.getResourceId(1, 0);
                    ThreadLocal threadLocal = ro2.a;
                    try {
                        colorStateList = ro2.a(resources2, resources2.getXml(resourceId), theme);
                    } catch (Exception e) {
                        Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                    }
                }
            } else {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            ucfVar2.c = colorStateList2;
        }
        boolean z = ucfVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        ucfVar2.e = z;
        float f = tcfVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        tcfVar.j = f;
        float f2 = tcfVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        tcfVar.k = f2;
        if (tcfVar.j > 0.0f) {
            if (f2 > 0.0f) {
                tcfVar.h = d.getDimension(3, tcfVar.h);
                float dimension = d.getDimension(2, tcfVar.i);
                tcfVar.i = dimension;
                if (tcfVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = tcfVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        tcfVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            tcfVar.m = string;
                            tcfVar.o.put(string, tcfVar);
                        }
                        d.recycle();
                        ucfVar.a = getChangingConfigurations();
                        ucfVar.k = true;
                        ucf ucfVar3 = this.c;
                        tcf tcfVar2 = ucfVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        qcf qcfVar = tcfVar2.g;
                        bu buVar = tcfVar2.o;
                        arrayDeque.push(qcfVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                qcf qcfVar2 = (qcf) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? scfVar = new scf();
                                    scfVar.e = 0.0f;
                                    scfVar.g = 1.0f;
                                    scfVar.h = 1.0f;
                                    scfVar.i = 0.0f;
                                    scfVar.j = 1.0f;
                                    scfVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    scfVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    scfVar.m = join2;
                                    scfVar.n = 4.0f;
                                    TypedArray d2 = r4i.d(resources, theme, attributeSet, pf0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            scfVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            scfVar.a = dyh.c(string3);
                                        }
                                        scfVar.f = r4i.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = scfVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        scfVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = scfVar.l;
                                        if (i5 != 0) {
                                            if (i5 != 1) {
                                                if (i5 != 2) {
                                                    cap = cap3;
                                                } else {
                                                    cap = Paint.Cap.SQUARE;
                                                }
                                            } else {
                                                cap = Paint.Cap.ROUND;
                                            }
                                        } else {
                                            cap = cap2;
                                        }
                                        scfVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = scfVar.m;
                                        if (i6 != 0) {
                                            if (i6 != 1) {
                                                if (i6 != 2) {
                                                    join = join3;
                                                } else {
                                                    join = Paint.Join.BEVEL;
                                                }
                                            } else {
                                                join = Paint.Join.ROUND;
                                            }
                                        } else {
                                            join = join2;
                                        }
                                        scfVar.m = join;
                                        float f4 = scfVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        scfVar.n = f4;
                                        scfVar.d = r4i.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = scfVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        scfVar.g = f5;
                                        float f6 = scfVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        scfVar.e = f6;
                                        float f7 = scfVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        scfVar.j = f7;
                                        float f8 = scfVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        scfVar.k = f8;
                                        float f9 = scfVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        scfVar.i = f9;
                                        int i9 = scfVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        scfVar.c = i9;
                                    }
                                    d2.recycle();
                                    qcfVar2.b.add(scfVar);
                                    if (scfVar.getPathName() != null) {
                                        buVar.put(scfVar.getPathName(), scfVar);
                                    }
                                    ucfVar3.a = ucfVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    scf scfVar2 = new scf();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = r4i.d(resources, theme, attributeSet, pf0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            scfVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            scfVar2.a = dyh.c(string5);
                                        }
                                        if (!r4i.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        scfVar2.c = i4;
                                        d3.recycle();
                                    }
                                    qcfVar2.b.add(scfVar2);
                                    if (scfVar2.getPathName() != null) {
                                        buVar.put(scfVar2.getPathName(), scfVar2);
                                    }
                                    ucfVar3.a = ucfVar3.a;
                                } else if ("group".equals(name)) {
                                    qcf qcfVar3 = new qcf();
                                    TypedArray d4 = r4i.d(resources, theme, attributeSet, pf0.c);
                                    float f10 = qcfVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    qcfVar3.c = f10;
                                    qcfVar3.d = d4.getFloat(1, qcfVar3.d);
                                    qcfVar3.e = d4.getFloat(2, qcfVar3.e);
                                    float f11 = qcfVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    qcfVar3.f = f11;
                                    float f12 = qcfVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    qcfVar3.g = f12;
                                    float f13 = qcfVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    qcfVar3.h = f13;
                                    float f14 = qcfVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    qcfVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        qcfVar3.k = string6;
                                    }
                                    qcfVar3.c();
                                    d4.recycle();
                                    qcfVar2.b.add(qcfVar3);
                                    arrayDeque.push(qcfVar3);
                                    if (qcfVar3.getGroupName() != null) {
                                        buVar.put(qcfVar3.getGroupName(), qcfVar3);
                                    }
                                    ucfVar3.a = ucfVar3.a;
                                }
                                i3 = 1;
                            } else {
                                i2 = depth;
                                i3 = 1;
                                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                                    arrayDeque.pop();
                                }
                            }
                            eventType = xmlPullParser.next();
                            i7 = i3;
                            depth = i2;
                        }
                        if (!z2) {
                            this.d = d(ucfVar.c, ucfVar.d);
                            return;
                        }
                        throw new XmlPullParserException("no path defined");
                    }
                    throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
                }
                throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
            }
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
    }

    @Override
    public final void invalidateSelf() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override
    public final boolean isAutoMirrored() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.isAutoMirrored();
        }
        return this.c.e;
    }

    @Override
    public final boolean isStateful() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            ucf ucfVar = this.c;
            if (ucfVar != null) {
                tcf tcfVar = ucfVar.b;
                Boolean bool = tcfVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(tcfVar.g.a());
                    tcfVar.n = bool;
                }
                if (!bool.booleanValue()) {
                    ColorStateList colorStateList = this.c.c;
                    if (colorStateList == null || !colorStateList.isStateful()) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final Drawable mutate() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f && super.mutate() == this) {
            ucf ucfVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (ucfVar != null) {
                constantState.a = ucfVar.a;
                tcf tcfVar = new tcf(ucfVar.b);
                constantState.b = tcfVar;
                if (ucfVar.b.e != null) {
                    tcfVar.e = new Paint(ucfVar.b.e);
                }
                if (ucfVar.b.d != null) {
                    constantState.b.d = new Paint(ucfVar.b.d);
                }
                constantState.c = ucfVar.c;
                constantState.d = ucfVar.d;
                constantState.e = ucfVar.e;
            }
            this.c = constantState;
            this.f = true;
        }
        return this;
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        ucf ucfVar = this.c;
        ColorStateList colorStateList = ucfVar.c;
        if (colorStateList != null && (mode = ucfVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        tcf tcfVar = ucfVar.b;
        Boolean bool = tcfVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(tcfVar.g.a());
            tcfVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = ucfVar.b.g.b(iArr);
            ucfVar.k |= b;
            if (b) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override
    public final void setAlpha(int i) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.c.b.getRootAlpha() != i) {
            this.c.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.c.e = z;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.e = colorFilter;
        invalidateSelf();
    }

    @Override
    public final void setTint(int i) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        ucf ucfVar = this.c;
        if (ucfVar.c != colorStateList) {
            ucfVar.c = colorStateList;
            this.d = d(colorStateList, ucfVar.d);
            invalidateSelf();
        }
    }

    @Override
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        ucf ucfVar = this.c;
        if (ucfVar.d != mode) {
            ucfVar.d = mode;
            this.d = d(ucfVar.c, mode);
            invalidateSelf();
        }
    }

    @Override
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        return super.setVisible(z, z2);
    }

    @Override
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public wcf(ucf ucfVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = ucfVar;
        this.d = d(ucfVar.c, ucfVar.d);
    }

    @Override
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
