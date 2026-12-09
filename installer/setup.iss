﻿[Setup]
#include "version.iss"
AppId={{819EE8B9-69B9-48B9-B10A-90FAEFD06D7F}}
AppName=Perde Stream Desktop
AppVersion={#AppVersion}
AppPublisher=Perde
AppPublisherURL=https://github.com/RecepDanis/Perde-Stream-Desktop
AppSupportURL=https://github.com/RecepDanis/Perde-Stream-Desktop
AppUpdatesURL=https://github.com/RecepDanis/Perde-Stream-Desktop
VersionInfoVersion={#NumericVersion}
VersionInfoCompany=Perde
VersionInfoDescription=Perde Stream Desktop Kurulumu
VersionInfoProductName=Perde Stream Desktop
VersionInfoProductVersion={#NumericVersion}
VersionInfoTextVersion={#AppVersion}
VersionInfoCopyright=GPL-3.0 Perde
DefaultDirName={autopf}\Perde-Stream-Desktop
PrivilegesRequired=admin
DefaultGroupName=Perde Stream Desktop
AllowNoIcons=yes
SetupIconFile=..\desktop-app\src\main\resources\app_icon.ico
UninstallDisplayIcon={app}\Perde-Stream-Desktop.exe
; Output directory for the compiled installer
OutputDir=..\desktop-app\build\outputs
OutputBaseFilename=Perde-Stream-Setup-{#AppVersion}-windows-x64
Compression=lzma2/ultra64
SolidCompression=yes
LZMAUseSeparateProcess=yes
ArchitecturesAllowed=x64
ArchitecturesInstallIn64BitMode=x64
TimeStampsInUTC=yes
WizardStyle=modern
DisableProgramGroupPage=yes
DisableReadyPage=yes
CloseApplications=force
RestartApplications=no
LicenseFile=..\LICENSE

[Languages]
Name: "turkish"; MessagesFile: "compiler:Languages\Turkish.isl"

[Tasks]
Name: "desktopicon"; Description: "{cm:CreateDesktopIcon}"; GroupDescription: "{cm:AdditionalIcons}"

[Dirs]
Name: "{app}"; Permissions: users-readexec authusers-readexec

[Files]
; Copy all files and folders from the AppImage output
Source: "..\desktop-app\build\compose\binaries\main-release\app\Perde-Stream-Desktop\*"; DestDir: "{app}"; Flags: ignoreversion recursesubdirs createallsubdirs

[Icons]
Name: "{group}\Perde Stream Desktop"; Filename: "{app}\Perde-Stream-Desktop.exe"
Name: "{group}\{cm:UninstallProgram,Perde Stream Desktop}"; Filename: "{uninstallexe}"
Name: "{autodesktop}\Perde Stream Desktop"; Filename: "{app}\Perde-Stream-Desktop.exe"; Tasks: desktopicon

[Run]
Filename: "{app}\Perde-Stream-Desktop.exe"; Description: "{cm:LaunchProgram,Perde Stream Desktop}"; Flags: nowait postinstall skipifsilent runasoriginaluser

[Code]
var
  DownloadPage: TDownloadWizardPage;

function OnDownloadProgress(const Url, FileName: String; const Progress, ProgressMax: Int64): Boolean;
begin
  Result := True;
end;

procedure InitializeWizard;
begin
  // Keep individual file extraction visible for transparent progress
  WizardForm.FilenameLabel.Visible := True;
  WizardForm.StatusLabel.Caption := 'Perde Stream Desktop kuruluyor, lütfen bekleyin...';
  DownloadPage := CreateDownloadPage(SetupMessage(msgWizardPreparing), 'Gerekli bileşenler indiriliyor...', @OnDownloadProgress);
end;

procedure CurStepChanged(CurStep: TSetupStep);
begin
  if CurStep = ssInstall then
  begin
    WizardForm.StatusLabel.Caption := 'Uygulama dosyaları açılıyor...';
  end
  else if CurStep = ssPostInstall then
  begin
    WizardForm.StatusLabel.Caption := 'Kurulum tamamlanıyor, kısayollar oluşturuluyor...';
  end;
end;

function IsWebView2OrEdgeInstalled(): Boolean;
var
  Version: String;
begin
  // 1. Check WebView2 Evergreen Runtime registry keys (64-bit, 32-bit, and user)
  if RegQueryStringValue(HKLM64, 'SOFTWARE\WOW6432Node\Microsoft\EdgeUpdate\Clients\{F3017226-FE2A-4295-8BDF-00C3A9A7E4C5}', 'pv', Version) and (Version <> '') then
  begin
    Result := True;
    Exit;
  end;
  if RegQueryStringValue(HKLM32, 'SOFTWARE\Microsoft\EdgeUpdate\Clients\{F3017226-FE2A-4295-8BDF-00C3A9A7E4C5}', 'pv', Version) and (Version <> '') then
  begin
    Result := True;
    Exit;
  end;
  if RegQueryStringValue(HKLM, 'SOFTWARE\WOW6432Node\Microsoft\EdgeUpdate\Clients\{F3017226-FE2A-4295-8BDF-00C3A9A7E4C5}', 'pv', Version) and (Version <> '') then
  begin
    Result := True;
    Exit;
  end;
  if RegQueryStringValue(HKLM, 'SOFTWARE\Microsoft\EdgeUpdate\Clients\{F3017226-FE2A-4295-8BDF-00C3A9A7E4C5}', 'pv', Version) and (Version <> '') then
  begin
    Result := True;
    Exit;
  end;
  if RegQueryStringValue(HKCU, 'Software\Microsoft\EdgeUpdate\Clients\{F3017226-FE2A-4295-8BDF-00C3A9A7E4C5}', 'pv', Version) and (Version <> '') then
  begin
    Result := True;
    Exit;
  end;

  // 2. Check Microsoft Edge Browser registry keys
  if RegQueryStringValue(HKLM, 'SOFTWARE\WOW6432Node\Microsoft\EdgeUpdate\Clients\{56EB18F8-B008-4CBD-B6D2-8C97FE7E9062}', 'pv', Version) and (Version <> '') then
  begin
    Result := True;
    Exit;
  end;
  if RegQueryStringValue(HKLM, 'SOFTWARE\Microsoft\EdgeUpdate\Clients\{56EB18F8-B008-4CBD-B6D2-8C97FE7E9062}', 'pv', Version) and (Version <> '') then
  begin
    Result := True;
    Exit;
  end;

  // 3. Check physical filesystem paths
  if DirExists(ExpandConstant('{commonpf32}\Microsoft\EdgeWebView\Application')) or
     DirExists(ExpandConstant('{commonpf}\Microsoft\EdgeWebView\Application')) or
     DirExists(ExpandConstant('{localappdata}\Microsoft\EdgeWebView\Application')) or
     FileExists(ExpandConstant('{commonpf32}\Microsoft\Edge\Application\msedge.exe')) or
     FileExists(ExpandConstant('{commonpf}\Microsoft\Edge\Application\msedge.exe')) then
  begin
    Result := True;
    Exit;
  end;

  Result := False;
end;

function IsVCRedistInstalled(): Boolean;
var
  Installed: Cardinal;
begin
  Result := (RegQueryDWordValue(HKLM64, 'SOFTWARE\Microsoft\VisualStudio\14.0\VC\Runtimes\x64', 'Installed', Installed) and (Installed = 1)) or
            (RegQueryDWordValue(HKLM, 'SOFTWARE\Microsoft\VisualStudio\14.0\VC\Runtimes\x64', 'Installed', Installed) and (Installed = 1));
end;

procedure RemoveOldMsiInstallation();
var
  SubKeys: TArrayOfString;
  I, ResultCode: Integer;
  DisplayName, ProductCode: String;
  RootKeys: array[0..1] of Integer;
  R: Integer;
begin
  RootKeys[0] := HKCU;
  RootKeys[1] := HKLM;

  for R := 0 to 1 do
  begin
    if RegGetSubkeyNames(RootKeys[R], 'Software\Microsoft\Windows\CurrentVersion\Uninstall', SubKeys) then
    begin
      for I := 0 to GetArrayLength(SubKeys) - 1 do
      begin
        ProductCode := SubKeys[I];
        if RegQueryStringValue(RootKeys[R], 'Software\Microsoft\Windows\CurrentVersion\Uninstall\' + ProductCode, 'DisplayName', DisplayName) then
        begin
          if (DisplayName = 'Perde-Stream-Desktop') or (DisplayName = 'Perde Stream Desktop') then
          begin
            WizardForm.StatusLabel.Caption := 'Önceki MSI kurulumu kaldırılıyor...';
            Exec('msiexec.exe', '/x ' + ProductCode + ' /quiet /norestart', '', SW_HIDE, ewWaitUntilTerminated, ResultCode);
          end;
        end;
      end;
    end;
  end;

  // Clean up legacy per-user directory if still left on disk
  if DirExists(ExpandConstant('{localappdata}\Programs\Perde-Stream-Desktop')) then
  begin
    DelTree(ExpandConstant('{localappdata}\Programs\Perde-Stream-Desktop'), True, True, True);
  end;

  // Clean up legacy machine MSI directory if left on disk
  if DirExists(ExpandConstant('{commonpf}\Perde-Stream-Desktop')) then
  begin
    DelTree(ExpandConstant('{commonpf}\Perde-Stream-Desktop'), True, True, True);
  end;
end;

function PrepareToInstall(var NeedsRestart: Boolean): String;
var
  ResultCode: Integer;
begin
  Result := '';

  // Clean up any old MSI installation to prevent duplicate entries and dual installs
  RemoveOldMsiInstallation();

  // Terminate any running instances of CloudStream and TorrServer to completely release file locks
  Exec('taskkill.exe', '/F /IM Perde-Stream-Desktop.exe', '', SW_HIDE, ewWaitUntilTerminated, ResultCode);
  Exec('taskkill.exe', '/F /IM torrserver.exe', '', SW_HIDE, ewWaitUntilTerminated, ResultCode);
  Sleep(300);

  // Check if Microsoft Edge or WebView2 is present (optional helper, never blocks installation)
  if not IsWebView2OrEdgeInstalled() then
  begin
    if MsgBox('Bu bilgisayarda Microsoft Edge WebView2 bulunamadı.' + #13#10#13#10 +
              'Perde Stream Desktop bazı oynatıcı denetimleri için WebView2 kullanır.' + #13#10#13#10 +
              'Şimdi indirilip kurulsun mu?',
              mbConfirmation, MB_YESNO) = IDYES then
    begin
      DownloadPage.Clear;
      DownloadPage.Add('https://go.microsoft.com/fwlink/p/?LinkId=2124703', 'MicrosoftEdgeWebview2Setup.exe', '');
      DownloadPage.Show;
      try
        try
          DownloadPage.Download;
          WizardForm.StatusLabel.Caption := 'Microsoft Edge WebView2 kuruluyor...';
          Exec(ExpandConstant('{tmp}\MicrosoftEdgeWebview2Setup.exe'), '/install', '', SW_SHOW, ewWaitUntilTerminated, ResultCode);
        except
          // Non-fatal: if download fails or user cancels, silently continue to install CloudStream
        end;
      finally
        DownloadPage.Hide;
      end;
    end;
  end;

  // Ensure Visual C++ 2015-2022 (x64) is installed for native binaries
  if not IsVCRedistInstalled() then
  begin
    DownloadPage.Clear;
    DownloadPage.Add('https://aka.ms/vs/17/release/vc_redist.x64.exe', 'vc_redist.x64.exe', '');
    DownloadPage.Show;
    try
      try
        DownloadPage.Download;
        WizardForm.StatusLabel.Caption := 'Visual C++ bileşenleri kuruluyor...';
        Exec(ExpandConstant('{tmp}\vc_redist.x64.exe'), '/quiet /norestart', '', SW_HIDE, ewWaitUntilTerminated, ResultCode);
      except
        // Non-fatal if VC++ download fails
      end;
    finally
      DownloadPage.Hide;
    end;
  end;
end;

function InitializeUninstall(): Boolean;
var
  ResultCode: Integer;
begin
  // Terminate any running instances of CloudStream and TorrServer to release file locks
  Exec('taskkill.exe', '/F /IM Perde-Stream-Desktop.exe', '', SW_HIDE, ewWaitUntilTerminated, ResultCode);
  Exec('taskkill.exe', '/F /IM torrserver.exe', '', SW_HIDE, ewWaitUntilTerminated, ResultCode);
  Sleep(300);
  Result := True;
end;

function InitializeSetup(): Boolean;
begin
  Result := True;
end;

procedure CurUninstallStepChanged(CurUninstallStep: TUninstallStep);
begin
  if CurUninstallStep = usPostUninstall then
  begin
    if MsgBox('Perde Stream Desktop kullanıcı verileri (izleme geçmişi, kütüphane, eklentiler) de silinsin mi?',
              mbConfirmation, MB_YESNO or MB_DEFBUTTON2) = IDYES then
    begin
      DelTree(ExpandConstant('{userappdata}\PerdeStreamDesktop'), True, True, True);
    end;
  end;
end;
