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
public final class yic extends uq2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public wic c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public yic() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new vic();
        this.c = constantState;
    }

    public static yic c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            yic yicVar = new yic();
            ThreadLocal threadLocal = ti9.a;
            yicVar.b = resources.getDrawable(i, theme);
            new xic(((Drawable) yicVar.b).getConstantState());
            return yicVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    yic yicVar2 = new yic();
                    yicVar2.inflate(resources, xml, asAttributeSet, theme);
                    return yicVar2;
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
                wic wicVar = this.c;
                Bitmap bitmap = wicVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != wicVar.f.getHeight()) {
                    wicVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    wicVar.k = true;
                }
                boolean z = this.h;
                wic wicVar2 = this.c;
                if (!z) {
                    wicVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(wicVar2.f);
                    vic vicVar = wicVar2.b;
                    vicVar.a(vicVar.g, vic.p, canvas2, min, min2);
                } else if (wicVar2.k || wicVar2.g != wicVar2.c || wicVar2.h != wicVar2.d || wicVar2.j != wicVar2.e || wicVar2.i != wicVar2.b.getRootAlpha()) {
                    wic wicVar3 = this.c;
                    wicVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(wicVar3.f);
                    vic vicVar2 = wicVar3.b;
                    vicVar2.a(vicVar2.g, vic.p, canvas3, min, min2);
                    wic wicVar4 = this.c;
                    wicVar4.g = wicVar4.c;
                    wicVar4.h = wicVar4.d;
                    wicVar4.i = wicVar4.b.getRootAlpha();
                    wicVar4.j = wicVar4.e;
                    wicVar4.k = false;
                }
                wic wicVar5 = this.c;
                if (wicVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (wicVar5.l == null) {
                        Paint paint2 = new Paint();
                        wicVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    wicVar5.l.setAlpha(wicVar5.b.getRootAlpha());
                    wicVar5.l.setColorFilter(colorFilter);
                    paint = wicVar5.l;
                }
                canvas.drawBitmap(wicVar5.f, (Rect) null, rect, paint);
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
            return new xic(((Drawable) this.b).getConstantState());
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
        wic wicVar = this.c;
        wicVar.b = new vic();
        TypedArray d = m7f.d(resources, theme, attributeSet, be0.b);
        wic wicVar2 = this.c;
        vic vicVar = wicVar2.b;
        if (!m7f.c(xmlPullParser, "tintMode")) {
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
        wicVar2.d = mode;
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
                    ThreadLocal threadLocal = xn2.a;
                    try {
                        colorStateList = xn2.a(resources2, resources2.getXml(resourceId), theme);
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
            wicVar2.c = colorStateList2;
        }
        boolean z = wicVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        wicVar2.e = z;
        float f = vicVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        vicVar.j = f;
        float f2 = vicVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        vicVar.k = f2;
        if (vicVar.j > 0.0f) {
            if (f2 > 0.0f) {
                vicVar.h = d.getDimension(3, vicVar.h);
                float dimension = d.getDimension(2, vicVar.i);
                vicVar.i = dimension;
                if (vicVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = vicVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        vicVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            vicVar.m = string;
                            vicVar.o.put(string, vicVar);
                        }
                        d.recycle();
                        wicVar.a = getChangingConfigurations();
                        wicVar.k = true;
                        wic wicVar3 = this.c;
                        vic vicVar2 = wicVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        sic sicVar = vicVar2.g;
                        os osVar = vicVar2.o;
                        arrayDeque.push(sicVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                sic sicVar2 = (sic) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? uicVar = new uic();
                                    uicVar.e = 0.0f;
                                    uicVar.g = 1.0f;
                                    uicVar.h = 1.0f;
                                    uicVar.i = 0.0f;
                                    uicVar.j = 1.0f;
                                    uicVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    uicVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    uicVar.m = join2;
                                    uicVar.n = 4.0f;
                                    TypedArray d2 = m7f.d(resources, theme, attributeSet, be0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            uicVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            uicVar.a = g1f.c(string3);
                                        }
                                        uicVar.f = m7f.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = uicVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        uicVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = uicVar.l;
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
                                        uicVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = uicVar.m;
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
                                        uicVar.m = join;
                                        float f4 = uicVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        uicVar.n = f4;
                                        uicVar.d = m7f.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = uicVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        uicVar.g = f5;
                                        float f6 = uicVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        uicVar.e = f6;
                                        float f7 = uicVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        uicVar.j = f7;
                                        float f8 = uicVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        uicVar.k = f8;
                                        float f9 = uicVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        uicVar.i = f9;
                                        int i9 = uicVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        uicVar.c = i9;
                                    }
                                    d2.recycle();
                                    sicVar2.b.add(uicVar);
                                    if (uicVar.getPathName() != null) {
                                        osVar.put(uicVar.getPathName(), uicVar);
                                    }
                                    wicVar3.a = wicVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    uic uicVar2 = new uic();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = m7f.d(resources, theme, attributeSet, be0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            uicVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            uicVar2.a = g1f.c(string5);
                                        }
                                        if (!m7f.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        uicVar2.c = i4;
                                        d3.recycle();
                                    }
                                    sicVar2.b.add(uicVar2);
                                    if (uicVar2.getPathName() != null) {
                                        osVar.put(uicVar2.getPathName(), uicVar2);
                                    }
                                    wicVar3.a = wicVar3.a;
                                } else if ("group".equals(name)) {
                                    sic sicVar3 = new sic();
                                    TypedArray d4 = m7f.d(resources, theme, attributeSet, be0.c);
                                    float f10 = sicVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    sicVar3.c = f10;
                                    sicVar3.d = d4.getFloat(1, sicVar3.d);
                                    sicVar3.e = d4.getFloat(2, sicVar3.e);
                                    float f11 = sicVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    sicVar3.f = f11;
                                    float f12 = sicVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    sicVar3.g = f12;
                                    float f13 = sicVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    sicVar3.h = f13;
                                    float f14 = sicVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    sicVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        sicVar3.k = string6;
                                    }
                                    sicVar3.c();
                                    d4.recycle();
                                    sicVar2.b.add(sicVar3);
                                    arrayDeque.push(sicVar3);
                                    if (sicVar3.getGroupName() != null) {
                                        osVar.put(sicVar3.getGroupName(), sicVar3);
                                    }
                                    wicVar3.a = wicVar3.a;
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
                            this.d = d(wicVar.c, wicVar.d);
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
            wic wicVar = this.c;
            if (wicVar != null) {
                vic vicVar = wicVar.b;
                Boolean bool = vicVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(vicVar.g.a());
                    vicVar.n = bool;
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
            wic wicVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (wicVar != null) {
                constantState.a = wicVar.a;
                vic vicVar = new vic(wicVar.b);
                constantState.b = vicVar;
                if (wicVar.b.e != null) {
                    vicVar.e = new Paint(wicVar.b.e);
                }
                if (wicVar.b.d != null) {
                    constantState.b.d = new Paint(wicVar.b.d);
                }
                constantState.c = wicVar.c;
                constantState.d = wicVar.d;
                constantState.e = wicVar.e;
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
        wic wicVar = this.c;
        ColorStateList colorStateList = wicVar.c;
        if (colorStateList != null && (mode = wicVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        vic vicVar = wicVar.b;
        Boolean bool = vicVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(vicVar.g.a());
            vicVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = wicVar.b.g.b(iArr);
            wicVar.k |= b;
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
        wic wicVar = this.c;
        if (wicVar.c != colorStateList) {
            wicVar.c = colorStateList;
            this.d = d(colorStateList, wicVar.d);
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
        wic wicVar = this.c;
        if (wicVar.d != mode) {
            wicVar.d = mode;
            this.d = d(wicVar.c, mode);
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

    public yic(wic wicVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = wicVar;
        this.d = d(wicVar.c, wicVar.d);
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
