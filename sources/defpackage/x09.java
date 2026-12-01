package defpackage;
public abstract class x09 extends ga1 implements h06 {
    public final boolean a;

    public x09(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x09.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final h06 getReflected() {
        if (!this.a) {
            e06 compute = compute();
            if (compute != this) {
                return (h06) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        hic.f("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final e06 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x09) {
            x09 x09Var = (x09) obj;
            if (getOwner().equals(x09Var.getOwner()) && getName().equals(x09Var.getName()) && getSignature().equals(x09Var.getSignature()) && uu5.a(getBoundReceiver(), x09Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof h06)) {
            return false;
        } else {
            return obj.equals(compute());
        }
    }

    public final int hashCode() {
        int hashCode = getName().hashCode();
        return getSignature().hashCode() + ((hashCode + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        e06 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
