package fun.exort.module;

import fun.exort.SansVisuals;
import fun.exort.module.list.render.hud.Hud;
import fun.exort.module.settings.Setting;
import fun.exort.util.chat.ChatUtil;
import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.List;

public class Module {
    private final String name, desc;
    private final ModuleCategory category;
    private int keybind;
    private boolean enabled;

    public final MinecraftClient mc = MinecraftClient.getInstance();

    private final List<Setting> settings = new ArrayList<>();

    public Module() {
        ModuleInformation information = getClass().getAnnotation(ModuleInformation.class);

        this.name = information.moduleName();
        this.desc = information.moduleDesc();
        this.category = information.moduleCategory();
        this.keybind = information.moduleKeybind();
    }

    public List<Setting> getSettings() {
        return settings;
    }

    public void addSetting(Setting setting) {
        settings.add(setting);
    }

    public Setting getSettingByName(String name) {
        for (Setting setting : settings) {
            if (setting.getName().equalsIgnoreCase(name)) {
                return setting;
            }
        }
        return null;
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return desc;
    }

    public ModuleCategory getCategory() {
        return category;
    }

    public int getKeybind() {
        return keybind;
    }

    public void setKeybind(int keybind) {
        this.keybind = keybind;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        if (this.enabled != enabled) {
            this.enabled = enabled;

            if (enabled) {
                onEnable();
            } else {
                onDisable();
            }
        }
    }

    public void onEnable() {
        SansVisuals.getInstance().getEventBus().register(this);
    }

    public void onDisable() {
        SansVisuals.getInstance().getEventBus().unregister(this);
    }

    public void toggle() {
        setEnabled(!isEnabled());

        Hud hud = SansVisuals.getInstance()
                .getModuleStorage()
                .get(Hud.class);

        if (hud.notification.getValue() && hud.isEnabled()) {
            ChatUtil.send(getName() + (enabled ? " был включен." : " был выключен."));
        }
    }
}