# 早安小闹钟｜Android 原生工程

卡通风格时钟日历 Android APP 工程，Java + Android SDK，无需第三方商业 SDK。

## 功能

- 24 小时制数字时钟，显示公历、星期及 Android ICU 农历日期。
- 月历浏览，可点选日期查看农历。
- 多组独立闹钟：每天、工作日、周末、自定义星期、仅一次；支持启用、停用、删除。
- 闹钟到时播放两次系统闹钟音，随后通过 Android TextToSpeech 普通话播报时间及天气。
- 每日天气播报时间可自定义；支持关闭。
- 通过手机位置获取天气，天气数据来自 Open-Meteo。
- 手机重启或应用更新后恢复闹钟。
- 本地保存闹钟及天气播报设置。

## 环境要求

- Android Studio（建议 Ladybug 或更新版本）
- JDK 17
- Android SDK Platform 35、Build Tools 35.0.0
- Android Gradle Plugin 8.7.3（Gradle 8.9）
- 最低 Android 8.0（API 26）

## 在 Android Studio 构建

1. 解压本工程 ZIP。
2. Android Studio 选择 **Open**，打开 `ClockCalendar` 文件夹。
3. 等待 Gradle Sync 完成，并安装提示的 SDK 组件。
4. 选择 **Build → Build Bundle(s) / APK(s) → Build APK(s)**。
5. Debug APK 通常生成在 `app/build/outputs/apk/debug/app-debug.apk`。

也可以在有 Android SDK 的环境中，在工程根目录运行：

```bash
gradle assembleDebug
```

## GitHub Actions 云端构建

将工程提交到 GitHub 仓库的 `main` 分支，或在仓库的 **Actions → Build Android APK → Run workflow** 手动运行。构建成功后，在该次运行的 Artifacts 中下载 `ClockCalendar-debug-apk`，解压即可得到 `app-debug.apk`。

## 首次安装设置

1. 安装 APK 并打开应用。
2. 允许位置权限和通知权限。
3. 开启手机定位，点击“自动定位并刷新天气”。
4. 添加闹钟或设置每日天气语音播报时间。
5. Android 12 及以上设备如提示“闹钟和提醒/精确闹钟”权限，请允许。
6. 若手机厂商系统有电池优化或自启动限制，请将本应用设为允许后台运行/允许自启动。
7. 若没有中文语音，请在 Android 系统的“文字转语音输出”中安装或选择中文语音数据。

## 权限与隐私

应用需要网络、位置、通知、精确闹钟、开机广播和媒体播放前台服务权限。位置只用于获取天气；工程未实现持续后台定位。天气请求发送经纬度到 Open-Meteo。闹钟与播报设置保存在应用本地 SharedPreferences。

## 重要说明 / 测试边界

- 这是可继续构建的 Android 原生源码工程，不是已签名发布 APK。本次交付环境没有 Android SDK/Gradle 构建环境，因此未在此处编译或真机验证 APK。
- Android 版本、厂商省电策略、权限状态可能影响精确闹钟的实际触发时机。请在目标手机上测试并按系统提示放行后台运行。
- 天气需要网络及可用的最近定位；首次定位时需授予位置权限并开启定位服务。
- 语音播报依赖系统 TTS 引擎及已安装的普通话语音包。
- 农历由 Android ICU ChineseCalendar 提供，具体节日/节气展示尚未加入。
- 当前闹钟播放两次短促系统提示音，再开始语音；未提供自定义铃声选择、贪睡/稍后提醒或响铃时长配置。
- Debug APK 仅用于测试。正式发布请配置自己的签名密钥，并在多款 Android 手机上验证。

## 项目结构

```text
ClockCalendar/
├── app/src/main/AndroidManifest.xml
├── app/src/main/java/com/example/clockcalendar/
│   ├── MainActivity.java       # 卡通主界面、日历、闹钟管理
│   ├── AlarmItem.java          # 闹钟数据模型
│   ├── AlarmStore.java         # 本地存储
│   ├── AlarmScheduler.java     # 精确闹钟调度与重启恢复
│   ├── AlarmReceiver.java      # 闹钟触发
│   ├── WeatherSpeechService.java # 双响铃及语音播报
│   ├── WeatherData.java        # 定位天气数据
│   └── BootReceiver.java       # 开机恢复
├── .github/workflows/build-apk.yml
├── build.gradle
├── settings.gradle
└── README.md
```
