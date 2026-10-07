import { StatusBar } from 'expo-status-bar';
import { useState } from 'react';
import {
  Alert,
  SafeAreaView,
  ScrollView,
  StyleSheet,
  Text,
  TextInput,
  TouchableOpacity,
  View,
} from 'react-native';

const API_BASE_URL = 'http://localhost:8080/api/v1';

type AuthResponse = {
  token: string;
  tokenType: string;
  expiresIn: number;
};

type TransferResponse = {
  id: number;
  senderIban: string;
  receiverIban: string;
  amount: number;
  timestamp: string;
  status: string;
};

export default function App() {
  const [email, setEmail] = useState('emma.doe@euroconnect.com');
  const [password, setPassword] = useState('EuroConnect123!');
  const [token, setToken] = useState('');
  const [isLoading, setIsLoading] = useState(false);
  const [screen, setScreen] = useState<'login' | 'dashboard'>('login');
  const [senderIban, setSenderIban] = useState('DE89370400440532013000');
  const [receiverIban, setReceiverIban] = useState('TR120006200000000001234567');
  const [amount, setAmount] = useState('250');
  const [lastTransfer, setLastTransfer] = useState<TransferResponse | null>(null);

  const handleLogin = async () => {
    setIsLoading(true);

    try {
      const response = await fetch(`${API_BASE_URL}/auth/login`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ email, password }),
      });

      const data = (await response.json()) as AuthResponse & { message?: string };

      if (!response.ok) {
        throw new Error(data.message ?? 'Login failed');
      }

      setToken(data.token);
      setScreen('dashboard');
      Alert.alert('Success', 'Logged in successfully');
    } catch (error) {
      Alert.alert('Login failed', error instanceof Error ? error.message : 'Unable to log in');
    } finally {
      setIsLoading(false);
    }
  };

  const handleTransfer = async () => {
    if (!token) {
      Alert.alert('Session missing', 'Please log in again');
      return;
    }

    const numericAmount = Number(amount);
    if (!senderIban || !receiverIban || !numericAmount || numericAmount <= 0) {
      Alert.alert('Invalid transfer', 'Check the IBANs and amount');
      return;
    }

    setIsLoading(true);

    try {
      const response = await fetch(`${API_BASE_URL}/payments/transfer`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          Authorization: `Bearer ${token}`,
        },
        body: JSON.stringify({ senderIban, receiverIban, amount: numericAmount }),
      });

      const data = (await response.json()) as TransferResponse & { message?: string };

      if (!response.ok) {
        throw new Error(data.message ?? 'Transfer failed');
      }

      setLastTransfer(data);
      Alert.alert('Transfer complete', `€${numericAmount} sent successfully`);
    } catch (error) {
      Alert.alert('Transfer failed', error instanceof Error ? error.message : 'Unable to complete transfer');
    } finally {
      setIsLoading(false);
    }
  };

  const logout = () => {
    setToken('');
    setLastTransfer(null);
    setScreen('login');
  };

  if (screen === 'login') {
    return (
      <SafeAreaView style={styles.safeArea}>
        <StatusBar style="dark" />
        <View style={styles.loginContainer}>
          <Text style={styles.brand}>EuroConnect</Text>
          <Text style={styles.title}>Secure banking</Text>
          <Text style={styles.subtitle}>Sign in to continue</Text>

          <TextInput style={styles.input} value={email} onChangeText={setEmail} placeholder="Email" autoCapitalize="none" keyboardType="email-address" />
          <TextInput style={styles.input} value={password} onChangeText={setPassword} placeholder="Password" secureTextEntry />

          <TouchableOpacity style={styles.primaryButton} onPress={handleLogin} disabled={isLoading}>
            <Text style={styles.primaryButtonText}>{isLoading ? 'Signing in...' : 'Sign in'}</Text>
          </TouchableOpacity>

          <Text style={styles.hint}>Demo: emma.doe@euroconnect.com</Text>
          <Text style={styles.hint}>Password: EuroConnect123!</Text>
        </View>
      </SafeAreaView>
    );
  }

  return (
    <SafeAreaView style={styles.safeArea}>
      <StatusBar style="dark" />
      <ScrollView contentContainerStyle={styles.container}>
        <View style={styles.topRow}>
          <View>
            <Text style={styles.kicker}>Welcome back</Text>
            <Text style={styles.heading}>Emma Doe</Text>
          </View>
          <TouchableOpacity onPress={logout}>
            <Text style={styles.logoutText}>Logout</Text>
          </TouchableOpacity>
        </View>

        <View style={styles.balanceCard}>
          <Text style={styles.balanceLabel}>Available balance</Text>
          <Text style={styles.balanceValue}>€5,000.00</Text>
          <Text style={styles.balanceMeta}>Primary EUR account</Text>
        </View>

        <View style={styles.card}>
          <Text style={styles.cardTitle}>Quick transfer</Text>

          <Text style={styles.fieldLabel}>Sender IBAN</Text>
          <TextInput style={styles.input} value={senderIban} onChangeText={setSenderIban} autoCapitalize="characters" />

          <Text style={styles.fieldLabel}>Receiver IBAN</Text>
          <TextInput style={styles.input} value={receiverIban} onChangeText={setReceiverIban} autoCapitalize="characters" />

          <Text style={styles.fieldLabel}>Amount</Text>
          <TextInput style={styles.input} value={amount} onChangeText={setAmount} keyboardType="decimal-pad" />

          <TouchableOpacity style={styles.primaryButton} onPress={handleTransfer} disabled={isLoading}>
            <Text style={styles.primaryButtonText}>{isLoading ? 'Processing...' : 'Send transfer'}</Text>
          </TouchableOpacity>
        </View>

        {lastTransfer ? (
          <View style={styles.successCard}>
            <Text style={styles.successTitle}>Transfer confirmed</Text>
            <Text style={styles.successText}>Sent €{lastTransfer.amount} to {lastTransfer.receiverIban}</Text>
            <Text style={styles.successText}>Status: {lastTransfer.status}</Text>
          </View>
        ) : null}
      </ScrollView>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  safeArea: { flex: 1, backgroundColor: '#F3F6FB' },
  loginContainer: { flex: 1, justifyContent: 'center', paddingHorizontal: 24, backgroundColor: '#F3F6FB' },
  brand: { fontSize: 28, fontWeight: '800', color: '#111827', marginBottom: 8 },
  title: { fontSize: 32, fontWeight: '700', color: '#111827' },
  subtitle: { fontSize: 16, color: '#6B7280', marginTop: 8, marginBottom: 24 },
  input: { backgroundColor: '#FFFFFF', borderWidth: 1, borderColor: '#DDE5F0', borderRadius: 12, paddingHorizontal: 14, paddingVertical: 14, fontSize: 16, marginBottom: 14, color: '#111827' },
  primaryButton: { backgroundColor: '#0F172A', borderRadius: 12, paddingVertical: 15, alignItems: 'center', marginTop: 8 },
  primaryButtonText: { color: '#FFFFFF', fontSize: 16, fontWeight: '700' },
  hint: { color: '#4B5563', fontSize: 13, marginTop: 10 },
  container: { padding: 20, paddingBottom: 40 },
  topRow: { flexDirection: 'row', justifyContent: 'space-between', alignItems: 'center', marginBottom: 18 },
  kicker: { color: '#64748B', fontSize: 14, fontWeight: '600' },
  heading: { color: '#111827', fontSize: 30, fontWeight: '800', marginTop: 4 },
  logoutText: { color: '#2563EB', fontWeight: '700' },
  balanceCard: { backgroundColor: '#0F172A', borderRadius: 20, padding: 20, marginBottom: 18 },
  balanceLabel: { color: '#CBD5E1', fontSize: 13 },
  balanceValue: { color: '#FFFFFF', fontSize: 34, fontWeight: '800', marginTop: 10 },
  balanceMeta: { color: '#DDE7F6', fontSize: 12, marginTop: 10 },
  card: { backgroundColor: '#FFFFFF', borderRadius: 18, padding: 18, marginBottom: 18, borderWidth: 1, borderColor: '#E5E7EB' },
  cardTitle: { color: '#111827', fontSize: 20, fontWeight: '700', marginBottom: 12 },
  fieldLabel: { color: '#374151', fontSize: 13, fontWeight: '600', marginBottom: 8, marginTop: 6 },
  successCard: { backgroundColor: '#E8F8EF', borderRadius: 16, padding: 16, borderWidth: 1, borderColor: '#C7EED7' },
  successTitle: { color: '#0F6A42', fontSize: 15, fontWeight: '800', marginBottom: 6 },
  successText: { color: '#1F5D3B', fontSize: 13 },
});
