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
public final class zkf extends yp2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public xkf c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public zkf() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new wkf();
        this.c = constantState;
    }

    public static zkf c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            zkf zkfVar = new zkf();
            ThreadLocal threadLocal = fi9.a;
            zkfVar.b = resources.getDrawable(i, theme);
            new ykf(((Drawable) zkfVar.b).getConstantState());
            return zkfVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    zkf zkfVar2 = new zkf();
                    zkfVar2.inflate(resources, xml, asAttributeSet, theme);
                    return zkfVar2;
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
                xkf xkfVar = this.c;
                Bitmap bitmap = xkfVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != xkfVar.f.getHeight()) {
                    xkfVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    xkfVar.k = true;
                }
                boolean z = this.h;
                xkf xkfVar2 = this.c;
                if (!z) {
                    xkfVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(xkfVar2.f);
                    wkf wkfVar = xkfVar2.b;
                    wkfVar.a(wkfVar.g, wkf.p, canvas2, min, min2);
                } else if (xkfVar2.k || xkfVar2.g != xkfVar2.c || xkfVar2.h != xkfVar2.d || xkfVar2.j != xkfVar2.e || xkfVar2.i != xkfVar2.b.getRootAlpha()) {
                    xkf xkfVar3 = this.c;
                    xkfVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(xkfVar3.f);
                    wkf wkfVar2 = xkfVar3.b;
                    wkfVar2.a(wkfVar2.g, wkf.p, canvas3, min, min2);
                    xkf xkfVar4 = this.c;
                    xkfVar4.g = xkfVar4.c;
                    xkfVar4.h = xkfVar4.d;
                    xkfVar4.i = xkfVar4.b.getRootAlpha();
                    xkfVar4.j = xkfVar4.e;
                    xkfVar4.k = false;
                }
                xkf xkfVar5 = this.c;
                if (xkfVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (xkfVar5.l == null) {
                        Paint paint2 = new Paint();
                        xkfVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    xkfVar5.l.setAlpha(xkfVar5.b.getRootAlpha());
                    xkfVar5.l.setColorFilter(colorFilter);
                    paint = xkfVar5.l;
                }
                canvas.drawBitmap(xkfVar5.f, (Rect) null, rect, paint);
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
            return new ykf(((Drawable) this.b).getConstantState());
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
        xkf xkfVar = this.c;
        xkfVar.b = new wkf();
        TypedArray d = vdi.d(resources, theme, attributeSet, jf0.b);
        xkf xkfVar2 = this.c;
        wkf wkfVar = xkfVar2.b;
        if (!vdi.c(xmlPullParser, "tintMode")) {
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
        xkfVar2.d = mode;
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
                    ThreadLocal threadLocal = dn2.a;
                    try {
                        colorStateList = dn2.a(resources2, resources2.getXml(resourceId), theme);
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
            xkfVar2.c = colorStateList2;
        }
        boolean z = xkfVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        xkfVar2.e = z;
        float f = wkfVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        wkfVar.j = f;
        float f2 = wkfVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        wkfVar.k = f2;
        if (wkfVar.j > 0.0f) {
            if (f2 > 0.0f) {
                wkfVar.h = d.getDimension(3, wkfVar.h);
                float dimension = d.getDimension(2, wkfVar.i);
                wkfVar.i = dimension;
                if (wkfVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = wkfVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        wkfVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            wkfVar.m = string;
                            wkfVar.o.put(string, wkfVar);
                        }
                        d.recycle();
                        xkfVar.a = getChangingConfigurations();
                        xkfVar.k = true;
                        xkf xkfVar3 = this.c;
                        wkf wkfVar2 = xkfVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        tkf tkfVar = wkfVar2.g;
                        cu cuVar = wkfVar2.o;
                        arrayDeque.push(tkfVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                tkf tkfVar2 = (tkf) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? vkfVar = new vkf();
                                    vkfVar.e = 0.0f;
                                    vkfVar.g = 1.0f;
                                    vkfVar.h = 1.0f;
                                    vkfVar.i = 0.0f;
                                    vkfVar.j = 1.0f;
                                    vkfVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    vkfVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    vkfVar.m = join2;
                                    vkfVar.n = 4.0f;
                                    TypedArray d2 = vdi.d(resources, theme, attributeSet, jf0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            vkfVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            vkfVar.a = f6i.c(string3);
                                        }
                                        vkfVar.f = vdi.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = vkfVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        vkfVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = vkfVar.l;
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
                                        vkfVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = vkfVar.m;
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
                                        vkfVar.m = join;
                                        float f4 = vkfVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        vkfVar.n = f4;
                                        vkfVar.d = vdi.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = vkfVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        vkfVar.g = f5;
                                        float f6 = vkfVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        vkfVar.e = f6;
                                        float f7 = vkfVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        vkfVar.j = f7;
                                        float f8 = vkfVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        vkfVar.k = f8;
                                        float f9 = vkfVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        vkfVar.i = f9;
                                        int i9 = vkfVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        vkfVar.c = i9;
                                    }
                                    d2.recycle();
                                    tkfVar2.b.add(vkfVar);
                                    if (vkfVar.getPathName() != null) {
                                        cuVar.put(vkfVar.getPathName(), vkfVar);
                                    }
                                    xkfVar3.a = xkfVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    vkf vkfVar2 = new vkf();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = vdi.d(resources, theme, attributeSet, jf0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            vkfVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            vkfVar2.a = f6i.c(string5);
                                        }
                                        if (!vdi.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        vkfVar2.c = i4;
                                        d3.recycle();
                                    }
                                    tkfVar2.b.add(vkfVar2);
                                    if (vkfVar2.getPathName() != null) {
                                        cuVar.put(vkfVar2.getPathName(), vkfVar2);
                                    }
                                    xkfVar3.a = xkfVar3.a;
                                } else if ("group".equals(name)) {
                                    tkf tkfVar3 = new tkf();
                                    TypedArray d4 = vdi.d(resources, theme, attributeSet, jf0.c);
                                    float f10 = tkfVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    tkfVar3.c = f10;
                                    tkfVar3.d = d4.getFloat(1, tkfVar3.d);
                                    tkfVar3.e = d4.getFloat(2, tkfVar3.e);
                                    float f11 = tkfVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    tkfVar3.f = f11;
                                    float f12 = tkfVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    tkfVar3.g = f12;
                                    float f13 = tkfVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    tkfVar3.h = f13;
                                    float f14 = tkfVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    tkfVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        tkfVar3.k = string6;
                                    }
                                    tkfVar3.c();
                                    d4.recycle();
                                    tkfVar2.b.add(tkfVar3);
                                    arrayDeque.push(tkfVar3);
                                    if (tkfVar3.getGroupName() != null) {
                                        cuVar.put(tkfVar3.getGroupName(), tkfVar3);
                                    }
                                    xkfVar3.a = xkfVar3.a;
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
                            this.d = d(xkfVar.c, xkfVar.d);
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
            xkf xkfVar = this.c;
            if (xkfVar != null) {
                wkf wkfVar = xkfVar.b;
                Boolean bool = wkfVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(wkfVar.g.a());
                    wkfVar.n = bool;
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
            xkf xkfVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (xkfVar != null) {
                constantState.a = xkfVar.a;
                wkf wkfVar = new wkf(xkfVar.b);
                constantState.b = wkfVar;
                if (xkfVar.b.e != null) {
                    wkfVar.e = new Paint(xkfVar.b.e);
                }
                if (xkfVar.b.d != null) {
                    constantState.b.d = new Paint(xkfVar.b.d);
                }
                constantState.c = xkfVar.c;
                constantState.d = xkfVar.d;
                constantState.e = xkfVar.e;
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
        xkf xkfVar = this.c;
        ColorStateList colorStateList = xkfVar.c;
        if (colorStateList != null && (mode = xkfVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        wkf wkfVar = xkfVar.b;
        Boolean bool = wkfVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(wkfVar.g.a());
            wkfVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = xkfVar.b.g.b(iArr);
            xkfVar.k |= b;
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
        xkf xkfVar = this.c;
        if (xkfVar.c != colorStateList) {
            xkfVar.c = colorStateList;
            this.d = d(colorStateList, xkfVar.d);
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
        xkf xkfVar = this.c;
        if (xkfVar.d != mode) {
            xkfVar.d = mode;
            this.d = d(xkfVar.c, mode);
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

    public zkf(xkf xkfVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = xkfVar;
        this.d = d(xkfVar.c, xkfVar.d);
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
