package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.ProfilingResult;
import android.util.Log;
import android.view.View;
import j$.util.function.Consumer$CC;
import java.io.File;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import org.telegram.messenger.FilesMigrationService;
public final class yz2 implements Consumer {
    public final byte a;
    public final Object b;
    public final Object c;

    public yz2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void accept(Object obj) {
        int i;
        p39 p39Var;
        float f;
        float f2;
        float[] fArr;
        byte b = this.a;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((b03) obj3).g((String) obj2, (ProfilingResult) obj);
                return;
            case 1:
                FilesMigrationService filesMigrationService = (FilesMigrationService) obj3;
                Path path = (Path) obj;
                boolean z = FilesMigrationService.c;
                File file = new File((File) obj2, path.getFileName().toString());
                if (Files.isDirectory(path, new LinkOption[0])) {
                    filesMigrationService.c(path.toFile(), file);
                    return;
                }
                try {
                    Files.move(path, file.toPath(), new CopyOption[0]);
                } catch (Exception e) {
                    ae4.g(e, false);
                    try {
                        path.toFile().delete();
                    } catch (Exception e2) {
                        ae4.g(e2, true);
                    }
                }
                filesMigrationService.b++;
                if (System.currentTimeMillis() > 20 || filesMigrationService.b >= filesMigrationService.a - 1) {
                    gl.d3(new lm3(filesMigrationService, filesMigrationService.b, (byte) 8));
                    return;
                }
                return;
            case 2:
                j49 j49Var = (j49) obj3;
                p39 p39Var2 = (p39) obj2;
                Canvas canvas = (Canvas) obj;
                wz3 wz3Var = j49Var.y;
                RectF rectF = wz3Var.N;
                WeakHashMap weakHashMap = wz3Var.O;
                Paint paint = wz3Var.c;
                long currentTimeMillis = System.currentTimeMillis() - wz3.g0;
                while (i2 < p39Var2.getChildCount()) {
                    View childAt = p39Var2.getChildAt(i2);
                    if ((childAt instanceof o39) && childAt.getVisibility() == 0) {
                        if (!weakHashMap.containsKey(childAt)) {
                            weakHashMap.put(childAt, Boolean.TRUE);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColor(-1);
                            gradientDrawable.setCornerRadius(gl.M(10.0f));
                            f2 = 2.5f;
                            f = 10.0f;
                            childAt.setBackground(new RippleDrawable(ColorStateList.valueOf(788529151), null, new InsetDrawable((Drawable) gradientDrawable, (int) gl.O(2.5f))));
                        } else {
                            f = 10.0f;
                            f2 = 2.5f;
                        }
                        String key = ((o39) childAt).getKey();
                        if (key != null && (fArr = (float[]) wz3Var.n.get(key)) != null) {
                            float b2 = wz3.b(fArr, currentTimeMillis);
                            if (b2 > 0.004f) {
                                float translationX = childAt.getTranslationX() + childAt.getLeft();
                                float translationY = childAt.getTranslationY() + childAt.getTop();
                                i = i2;
                                float O = (int) gl.O(f2);
                                p39Var = p39Var2;
                                rectF.set(translationX + O, translationY + O, (translationX + childAt.getWidth()) - O, (translationY + childAt.getHeight()) - O);
                                if (!childAt.isPressed()) {
                                    paint.setColor(788529151);
                                    paint.setAlpha((int) (46.0f * b2));
                                    canvas.drawRoundRect(rectF, gl.M(f), gl.M(f), paint);
                                }
                                i2 = i + 1;
                                p39Var2 = p39Var;
                            }
                        }
                    }
                    i = i2;
                    p39Var = p39Var2;
                    i2 = i + 1;
                    p39Var2 = p39Var;
                }
                if (!j49Var.d.J.isEmpty()) {
                    j49Var.y.invalidate();
                    return;
                }
                return;
            default:
                String str = (String) obj2;
                j13 j13Var = ((cfa) obj3).b;
                u80 u80Var = new u80(new v80(((Integer) obj).intValue()));
                try {
                    j13.g.getClass();
                    j13.g(j13Var.b.b(str, "profiling-manager-info"), h13.a.N(u80Var));
                    return;
                } catch (IOException e3) {
                    Log.w("FirebaseCrashlytics", "Could not persist Profiling Manager info " + str, e3);
                    return;
                }
        }
    }

    public final Consumer andThen(Consumer consumer) {
        byte b = this.a;
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
